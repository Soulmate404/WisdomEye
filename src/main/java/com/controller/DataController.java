package com.controller;

import com.alibaba.fastjson2.JSONObject;
import com.module.Result;
import com.service.DataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/data")
public class DataController {

    @Autowired
    private DataService dataService;

    @GetMapping("/count")
    public JSONObject getResultsCount(@RequestParam String beginTime,
                                    @RequestParam String endTime,
                                    @RequestParam String username) {
        log.info("获取结果数量 - 时间范围: {} - {}, 用户: {}", beginTime, endTime, username);
        JSONObject jsonObject = new JSONObject();
        try {
            int count = dataService.getResultsCount(beginTime, endTime, username);
            jsonObject.put("msg", "success");
            jsonObject.put("count", count);
        } catch (Exception e) {
            log.error("获取结果数量失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }
    //此处的page为一个意外错误，实为page_size,表示单页容量
    @GetMapping("/list")
    public JSONObject getResults(@RequestParam String beginTime,
                               @RequestParam String endTime,
                               @RequestParam String username,
                               @RequestParam(defaultValue = "0") int offset,
                               @RequestParam(defaultValue = "10") int page) {
        log.info("获取结果列表 - 时间范围: {} - {}, 用户: {}, 偏移量: {}, 页大小: {}", 
                beginTime, endTime, username, offset, page);
        JSONObject jsonObject = new JSONObject();
        try {
            List<Result> results = dataService.getResults(beginTime, endTime, username, offset, page);

            jsonObject.put("msg", "success");
            jsonObject.put("results", results);
        } catch (Exception e) {
            log.error("获取结果列表失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;
    }
    @GetMapping("/type")
    public JSONObject getResults(@RequestParam String type,@RequestParam String beginTime,@RequestParam String endTime) {
        log.info("获取类型记录 - 时间范围: {} - {}, 类型: {}",beginTime,endTime,type);
        JSONObject jsonObject = new JSONObject();
        try {
            int count = dataService.getCountByType(type,beginTime,endTime);
            jsonObject.put("msg", "success");
            jsonObject.put("count", count);
        } catch (Exception e) {
            log.error("获取结果数量失败: {}", e.getMessage(), e);
            jsonObject.put("msg", "fail");
            jsonObject.put("error", "操作失败");
        }
        return jsonObject;

    }

    @GetMapping("/image")
    public ResponseEntity<Resource> getImage(@RequestParam String picAddress) {
        log.info("获取图片请求 - 图片地址: {}", picAddress);
        Resource image = dataService.getImage(picAddress);
        
        if (image == null || !image.exists()) {
            log.warn("图片不存在: {}", picAddress);
            return ResponseEntity.notFound().build();
        }

        try {
            String contentType = Files.probeContentType(Paths.get(picAddress));
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(image);
        } catch (IOException e) {
            log.error("获取图片失败: {}", picAddress, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
} 