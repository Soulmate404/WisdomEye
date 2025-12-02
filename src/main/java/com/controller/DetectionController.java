package com.controller;

import com.alibaba.fastjson2.JSONObject;
import com.module.DetectionResult;
import com.service.DetectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/detection")
public class DetectionController {

    @Autowired
    private DetectionService detectionService;

    @PostMapping("/detect")
    public JSONObject detect(@RequestParam("file") MultipartFile file, @RequestParam("userId") int userId) {
        log.info("接收到检测请求 - userId: {}, fileName: {}", userId, file.getOriginalFilename());
        JSONObject response = new JSONObject();

        try {
            if (file.isEmpty()) {
                log.warn("上传的文件为空");
                response.put("msg", "fail");
                response.put("error", "请选择要上传的文件");
                return response;
            }

            // 检查文件类型（可选：根据实际需求调整支持的文件类型）
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                log.warn("不支持的文件类型: {}", contentType);
                response.put("msg", "fail");
                response.put("error", "只支持图片文件");
                return response;
            }

            // 调用服务进行检测
            DetectionResult result = detectionService.getDetectionResult(userId, file);

            
            // 构建响应，只返回必要的信息
            response.put("msg", "success");
            JSONObject data = new JSONObject();
            data.put("has_defection", true);
            data.put("defection_type", result.getDefection_type());
            response.put("data", data);
            
            log.info("检测完成 - userId: {}, hasDefection: {}", userId, result.isHas_defection());

        } catch (Exception e) {
            log.error("检测过程发生错误", e);
            response.put("msg", "fail");
            response.put("error", "检测失败" );
        }

        return response;
    }



} 