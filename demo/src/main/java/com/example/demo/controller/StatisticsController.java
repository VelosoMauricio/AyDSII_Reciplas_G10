package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.NumberListRequest;
import com.example.demo.model.StatisticsModel;
import com.example.demo.services.StatisticsService;

@RestController
public class StatisticsController {

  private final StatisticsService statisticsService;

  public StatisticsController(StatisticsService statisticsService) {
    this.statisticsService = statisticsService;
  }

  @PostMapping("/estadisticas")
  public StatisticsModel getStatistics(@RequestBody NumberListRequest request){
    return statisticsService.CalculateStatistics(request.getNumbers());
  }

}
