package com.alibaba.nacos.example.spring.boot.controller;

import com.alibaba.cloud.nacos.annotation.NacosConfig;
import com.alibaba.nacos.api.config.annotation.NacosValue;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import static org.springframework.web.bind.annotation.RequestMethod.GET;

import org.springframework.beans.factory.annotation.Value;

@Controller
@RequestMapping("config")
public class ConfigController {

  // @Value("${plainKey}")
  // String testKey;

  @NacosConfig(dataId = "routeconfig", group = "config", key = "rate")
  String rate;


  // @RequestMapping("/testPlainKey")
  // @ResponseBody
  // public String test() {
  //   return testKey;
  // }

  @RequestMapping("/rate")
  @ResponseBody
  public String rate() {
    return rate;
  }


}