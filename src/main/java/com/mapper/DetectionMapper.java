package com.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface DetectionMapper {
    @Insert("insert into result (has_defection,defection_type,time,userid,pic_address) values (#{has_defection},#{defection_type},#{time},#{userid},#{pic_address})")
    public int insertDefect(@Param("has_defection")boolean has_defection,
                            @Param("defection_type") String defection_type,
                            @Param("time")String time,
                            @Param("userid") int userid,
                            @Param("pic_address")String pic_address);
}
