/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */

package com.example.demo.dto.Nasa;

import java.util.List;

public record NasaPhotosResponse(List<Photo> latest_photos) {}