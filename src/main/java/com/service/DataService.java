package com.service;

import com.mapper.DataMapper;
import com.mapper.UserMapper;
import com.module.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class DataService {
    private static final Logger log = LoggerFactory.getLogger(DataService.class);

    @Autowired
    private DataMapper dataMapper;
    @Autowired
    private UserMapper userMapper;

    //-1代指选择全部
    public int getResultsCount(String beginTime, String endTime, String username) {
        Integer userId = null;
        if (!username.equals("-1")) {
            userId = userMapper.getUserIdByUsername(username);
        }

        if (!beginTime.equals("-1")) {
            return userId != null
                    ? dataMapper.selectCountByAll(beginTime, endTime, userId)
                    : dataMapper.selectCountByTime(beginTime, endTime);
        } else {
            return userId != null
                    ? dataMapper.selectCountByUser(userId)
                    : dataMapper.selectAllCount();
        }
    }


    public List<Result> getResults(String beginTime, String endTime, String username, int offset, int page) {
        Integer userId = null;
        if (!username.equals("-1")) {
            userId = userMapper.getUserIdByUsername(username);
        }

        if (!beginTime.equals("-1")) {
            if (userId != null) {
                return dataMapper.selectResultByAll(beginTime, endTime, userId, offset, page);
            } else {
                return dataMapper.selectResultByTime(beginTime, endTime, offset, page);
            }
        } else {
            if (userId != null) {
                return dataMapper.selectResultByUser(userId, offset, page);
            } else {
                return dataMapper.selectAllResult(offset, page);
            }
        }
    }

    public int getCountByType(String type, String beginTime, String endTime) {

        return beginTime.equals("-1")?
                dataMapper.selectCountByType(type,beginTime,endTime)
                : dataMapper.selectAllCountByType(type);
    }

    public Resource getImage(String picAddress) {
        try {
            File file = new File(picAddress);
            if (!file.exists()) {
                log.error("图片不存在: {}", picAddress);
                return null;
            }
            
            log.info("获取图片: {}", picAddress);
            return new FileSystemResource(file);
        } catch (Exception e) {
            log.error("获取图片失败: {}", picAddress, e);
            return null;
        }
    }
}