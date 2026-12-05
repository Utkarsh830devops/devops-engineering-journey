package com.utkarsh.risk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RiskController {

    @GetMapping("/risk")
    public String risk() {

        return "Risk Engine Running ✅";

    }

}
