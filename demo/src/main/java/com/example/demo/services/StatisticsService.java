package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.interfaces.iStatistics;
import com.example.demo.model.StatisticsModel;

@Service
public class StatisticsService implements iStatistics {

  @Override
  public StatisticsModel CalculateStatistics(List<Double> numbers) {
    if (numbers == null || numbers.isEmpty()) {
        return new StatisticsModel(0.0, 0.0, 0.0, 0);
    }

    double sum = 0.0;
    double min = Double.MAX_VALUE;
    double max = Double.MIN_VALUE;
    int count = 0;

    for (double n : numbers) {
        sum += n;
        min = Math.min(min, n);
        max = Math.max(max, n);
        count++;
    }

    double avg = sum / count;

    return new StatisticsModel(avg, min, max, count);
  }
}
