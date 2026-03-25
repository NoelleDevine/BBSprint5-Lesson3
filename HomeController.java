package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.Image;

import java.util.Arrays;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model) {
        // Mocking some data for your gallery
        List<Image> images = Arrays.asList(
            new Image("_MHA2872.jpg", "looking good"),
            new Image("_MHA2997.jpg", "The stunning Taj Mahal"),
            new Image("_MHA3265.jpg", "tower"),
            new Image("_MHA3075.jpg", "red fort" )
        );

        // This "imageList" string MUST match the th:each in your HTML
        model.addAttribute("imageList", images);

        return "home";
    }
}