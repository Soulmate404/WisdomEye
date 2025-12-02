package com.service;

import com.google.protobuf.ByteString;
import com.grpc.Detection;
import com.grpc.DetectionServiceGrpc;
import com.module.DetectionResult;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@Service
public class DetectionGrpcClient {
    @GrpcClient("detection-service")
    private DetectionServiceGrpc.DetectionServiceBlockingStub detectionStub;

    public DetectionResult detectDefect(MultipartFile file) throws IOException {
        try {
            // 构建请求
            Detection.DetectionRequest request = Detection.DetectionRequest.newBuilder()
                    .setImage(ByteString.copyFrom(file.getBytes()))
                    .build();

            // 发送请求并获取响应
            log.info("发送检测请求到 gRPC 服务器");
            Detection.DetectionResponse response = detectionStub.detect(request);
            log.info("收到检测响应: hasDefection={}, types={}, picAddress={}", 
                    response.getHasDefection(), 
                    response.getDefectionTypeList(),
                    response.getPicAddress());

            // 转换响应为 DetectionResult
            return DetectionResult.builder()
                    .has_defection(response.getHasDefection())
                    .defection_type(response.getDefectionTypeList().stream()
                            .mapToInt(Integer::intValue).toArray())
                    .pic_address(response.getPicAddress())
                    .build();
        } catch (Exception e) {
            log.error("gRPC 检测请求失败", e);
            throw e;
        }
    }
} 