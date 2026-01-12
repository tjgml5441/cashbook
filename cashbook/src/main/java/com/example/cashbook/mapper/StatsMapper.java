package com.example.cashbook.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StatsMapper {
    @Select("SELECT COUNT(*) FROM users")
    int getTotalUserCount();

    @Select("SELECT COUNT(*) FROM users WHERE DATE_FORMAT(created_at, '%Y-%m') = DATE_FORMAT(CURDATE(), '%Y-%m')")
    int getMonthlyNewUserCount();

    @Select("SELECT COUNT(*) FROM users WHERE DATE(created_at) = SUBDATE(CURDATE(), 1)")
    int getYesterdayNewUserCount();

    @Select("SELECT COUNT(*) FROM users WHERE DATE(created_at) = CURDATE()")
    int getTodayNewUserCount();

    @Select("SELECT DATE(created_at) as date, COUNT(*) as count " +
            "FROM users " +
            "WHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) " +
            "GROUP BY DATE(created_at) ORDER BY date ASC")
    List<Map<String, Object>> getWeeklyRegistrationTrend();
}