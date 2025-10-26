package com.alibaba.nacos.example.spring.boot.svc;

import org.springframework.stereotype.Service;

import com.alibaba.cloud.nacos.annotation.NacosConfigListener;


@Service
public class MyRateConfigService {

  @NacosConfigListener(dataId = "routeconfig",group = "config")
  public void rate(String rateConfig) {
    System.out.println("receiveRateConfig:"+rateConfig);
  }

}