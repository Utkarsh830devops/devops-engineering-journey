package com.utkarsh.portfolio;

import java.util.ArrayList;
import java.util.List;

import com.utkarsh.portfolio.model.ServiceStatus;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.client.RestTemplate;

@Controller
public class PortfolioController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/")
    public String dashboard(
            Model model) {

        List<ServiceStatus> services =
                new ArrayList<>();

        services.add(checkService(
                "Trade Service",
                "http://192.168.56.20:8086/actuator/health",
                "http://192.168.56.20:8086/trade"));

        services.add(checkService(
                "Client Service",
                "http://192.168.56.20:8087/actuator/health",
                "http://192.168.56.20:8087/client"));

        services.add(checkService(
                "Risk Engine",
                "http://192.168.56.20:8088/actuator/health",
                "http://192.168.56.20:8088/risk"));

        model.addAttribute(
                "services",
                services);

        return "dashboard";
    }

    private ServiceStatus checkService(
            String name,
            String healthUrl,
            String serviceUrl) {

        try {

            restTemplate.getForObject(
                    healthUrl,
                    String.class);

            return new ServiceStatus(
                    name,
                    "UP",
                    serviceUrl);

        } catch (Exception e) {

            return new ServiceStatus(
                    name,
                    "DOWN",
                    serviceUrl);
        }
    }
}
