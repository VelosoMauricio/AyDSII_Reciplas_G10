package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.interfaces.iInvertInterface;
import com.example.demo.model.InvertStringModel;



@Service
public class InvertStringService implements iInvertInterface {

    @Override
    public InvertStringModel invertString(String text) {
        String inverted = new StringBuilder(text).reverse().toString();
        return new InvertStringModel(text, inverted);
    }
}