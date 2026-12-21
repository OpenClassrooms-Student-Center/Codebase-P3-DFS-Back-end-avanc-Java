package com.equipit.equipment;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EquipmentPageController {
    @GetMapping("/")
    public String index() {
        return "index";
    }
}
