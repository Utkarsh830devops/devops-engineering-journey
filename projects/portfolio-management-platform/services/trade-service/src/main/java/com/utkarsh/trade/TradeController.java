package com.utkarsh.trade;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TradeController {

    @GetMapping("/trade")
    public String trade() {

        return "Trade Service Running ✅";

    }

}
