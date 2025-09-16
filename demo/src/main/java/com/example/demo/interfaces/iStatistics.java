package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.model.StatisticsModel;

public interface iStatistics {
  StatisticsModel CalculateStatistics(List<Double> numbers);
}
