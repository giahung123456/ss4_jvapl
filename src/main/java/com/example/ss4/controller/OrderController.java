package com.example.ss4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


    @Controller
    @RequestMapping("/bai3")
    public class OrderController {

        @GetMapping("/orders/{id}")
        @ResponseBody
        public String getOrderById(@PathVariable("id") Long id) {
            return "Chi tiet don hang so " + id;
        }
    }

