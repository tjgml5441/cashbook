package com.example.cashbook.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cashbook.service.StatsService;

@CrossOrigin
@RestController
@RequestMapping("/api/stats")
public class StatsController {
	// 여러 차트에 필요한 데이터셋을 변환하는 메서드 /api/totalMoneybyYear/
	private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardStats() {
        return statsService.getDashboardSummary();
    }
}
