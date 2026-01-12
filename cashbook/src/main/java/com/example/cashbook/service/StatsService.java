package com.example.cashbook.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.example.cashbook.mapper.StatsMapper;

@Service
public class StatsService {
    private final StatsMapper statsMapper;

    public StatsService(StatsMapper statsMapper) {
        this.statsMapper = statsMapper;
    }

    public Map<String, Object> getDashboardSummary() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", statsMapper.getTotalUserCount());
        stats.put("monthlyNewUsers", statsMapper.getMonthlyNewUserCount());
        stats.put("yesterdayNewUsers", statsMapper.getYesterdayNewUserCount());
        stats.put("todayNewUsers", statsMapper.getTodayNewUserCount());
        stats.put("weeklyTrend", statsMapper.getWeeklyRegistrationTrend());
        return stats;
    }
}