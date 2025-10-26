package com.alibaba.nacos.example.spring.boot.controller;

import com.alibaba.cloud.nacos.annotation.NacosConfig;
import com.alibaba.nacos.api.config.annotation.NacosValue;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.web.bind.annotation.RequestMethod.GET;

import org.springframework.beans.factory.annotation.Value;

// @Controller
// @RequestMapping("config")
@RestController("config")
public class ConfigController {

  @NacosConfig(dataId = "routeconfig", group = "config", key = "rate")
  String rate;

  // http://localhost:9090/rate
  @RequestMapping("/rate")
  public String rate() {
    return rate;
  }

  // http://localhost:9090/test
  @RequestMapping("/test")
  String test(){
    return "test";
  }

}