package com.example.demo.repository;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.Nasa.NasaPhotosRandomResponse;
import com.example.demo.dto.Nasa.NasaPhotosResponse;
import com.example.demo.dto.Nasa.Photo;


@Repository
public class NASARepository {
  private final RestTemplate restTemplate;
  private final String baseUrl = "https://api.nasa.gov/mars-photos/api/v1/rovers/curiosity";
  private final String apiKey;

  public NASARepository(RestTemplate restTemplate, @Value("${nasa.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
  }

  public NasaPhotosResponse fetchLatest(){
    String url = baseUrl + "/latest_photos?api_key=" + apiKey;
    return restTemplate.getForObject(url, NasaPhotosResponse.class);
  }


  public Photo fetchRandom(String date){
    String url = baseUrl + "/photos?earth_date=" + date + "&api_key=" + apiKey;
    NasaPhotosRandomResponse data = restTemplate.getForObject(url, NasaPhotosRandomResponse.class);

    Photo randomPhoto = data.photos().stream()
                         .skip(ThreadLocalRandom.current().nextInt(data.photos().size()))
                         .findFirst()
                         .orElse(null);


    return randomPhoto;
  }
}
