package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "toonhub";
    }

    @GetMapping("/index")
    public String index2() {
        return "index";
    }

    @GetMapping("/portfolio")
    public String portfolio() {
        return "portfolio";
    }

    @GetMapping("/aura")
    public String aura() {
        return "aura";
    }


    @GetMapping("/secure")
    public String securify() {
        return "securify";
    }

    @GetMapping("/echo")
    public String echo() {
        return "echo";
    }


    @GetMapping("/robot")
    public String robot() {
        return "robot";
    }


    @GetMapping("/city")
    public String city() {
        return "city";
    }


    @GetMapping("/train")
    public String train() {
        return "train";
    }


    @GetMapping("/flower")
    public String flower() {
        return "flower";
    }

    @GetMapping("/main")
    public String main() {
        return "main";
    }


    @GetMapping("/girl")
    public String girl() {
        return "girl";
    }

    @GetMapping("/nov")
    public String moon() {
        return "nov";
    }


    @GetMapping("/dino")
    public String dino() {
        return "dino";
    }


}
