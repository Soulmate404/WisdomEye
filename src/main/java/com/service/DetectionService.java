package com.service;

import com.alibaba.fastjson2.JSONArray;
import com.mapper.DetectionMapper;
import com.module.DetectionResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@Slf4j
@Service
public class DetectionService {
    @Autowired
    private DetectionMapper detectionMapper;

    @Autowired
    private DetectionGrpcClient detectionGrpcClient;

    public DetectionResult getDetectionResult(int userId, MultipartFile file) {
        try {
            // 调用 gRPC 服务进行检测
            DetectionResult result = detectionGrpcClient.detectDefect(file);
            log.info("检测结果: hasDefection={}, types={}, picAddress={}", 
                    result.isHas_defection(), 
                    result.getDefection_type(),
                    result.getPic_address());

            // 保存检测结果到数据库
            String currentTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            if(detectionMapper.insertDefect(
                    result.isHas_defection(),
                    Arrays.toString(result.getDefection_type()),
                    currentTime,
                    userId,
                    result.getPic_address()
            )!=1){
                throw new Exception("数据库保存失败");
            }
            log.info("检测结果已保存到数据库");

            return result;
        } catch (Exception e) {
            log.error("检测过程发生错误", e);
            throw new RuntimeException("检测失败: " + e.getMessage());
        }


    }
}
