package com.mapper;

import com.module.Result;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.type.IntegerTypeHandler;

import java.util.List;

@Mapper
public interface DataMapper {
    @Select("select  has_defection, defection_type, time, userid,pic_address from result where userid=#{userid} order by time DESC limit #{offset},#{page}")
    List<Result> selectResultByUser(@Param("userid") int userid, @Param("offset") int offset, @Param("page") int page);
    @Select("select Count(*) from result where userid=#{userid}")
    int selectCountByUser(@Param("userid") int userid);
    @Select("select  has_defection, defection_type, time, userid,pic_address from result where time between #{begin_time} and #{end_time} order by time DESC limit #{offset},#{page}")
    List<Result> selectResultByTime(@Param("begin_time")String begin_time, @Param("end_time")String end_time, @Param("offset") int offset, @Param("page") int page);
    @Select("select COUNT(*) from result where time between #{begin_time} and #{end_time}")
    int selectCountByTime(@Param("begin_time") String begin_time, @Param("end_time") String end_time);
    @Select("select  has_defection, defection_type, time, userid,pic_address from result where time between #{begin_time} and #{end_time} and userid=#{userid} order by time DESC limit #{offset},#{page}")
    List<Result> selectResultByAll(@Param("begin_time")String begin_time,@Param("end_time")String end_time,@Param("userid") int userid,@Param("offset")int offset,@Param("page") int page);
    @Select("select COUNT(*) from result where time between #{begin_time} and #{end_time} and userid=#{userid}")
    int selectCountByAll(@Param("begin_time")String begin_time,@Param("end_time")String end_time,@Param("userid") int userid);
    @Select("SELECT COUNT(*) FROM result WHERE defection_type LIKE CONCAT('%', #{type}, '%' ) and time between #{beginTime} and #{endTime}")
    int selectCountByType(@Param("type") String type,@Param("beginTime")String beginTime,@Param("endTime")String endTime);
    @Select("select  has_defection, defection_type, time, userid,pic_address from result order by time DESC limit #{offset},#{page}")
    List<Result> selectAllResult(@Param("offset")int offset,@Param("page") int page);
    @Select("select COUNT(*) from result")
    int selectAllCount();
    @Select("SELECT COUNT(*) FROM result WHERE defection_type LIKE CONCAT('%', #{type}, '%' ) ")
    int selectAllCountByType(@Param("type") String type);
}
