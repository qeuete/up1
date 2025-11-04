package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller()
public class HomeController {

    // Главная страница
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Калькулятор - форма
    @GetMapping("/calculator")
    public String calculator() {
        return "calculator";
    }

    // Калькулятор - обработка данных
    @PostMapping("/calculator")
    public ModelAndView calculate(
            @RequestParam("num1") double num1,
            @RequestParam("num2") double num2,
            @RequestParam("operation") String operation) {

        double result = 0;

        switch (operation) {
            case "add": result = num1 + num2; break;
            case "subtract": result = num1 - num2; break;
            case "multiply": result = num1 * num2; break;
            case "divide":
                if (num2 != 0) result = num1 / num2;
                break;
        }

        ModelAndView mav = new ModelAndView("result");
        mav.addObject("result", result);
        return mav;
    }

    // Конвертер валют - форма
    @GetMapping("/converter")
    public ModelAndView converter() {
        ModelAndView mav = new ModelAndView("converter");
        // Список валют
        String[] currencies = {"USD", "EUR", "RUB", "GBP"};
        mav.addObject("currencies", currencies);
        return mav;
    }

    // Конвертер валют - обработка данных
    @PostMapping("/converter")
    public ModelAndView convert(
            @RequestParam("amount") double amount,
            @RequestParam("from") String from,
            @RequestParam("to") String to) {

        // Простейшие курсы для примера
        double rate = 1;

        if (from.equals("USD") && to.equals("EUR")) rate = 0.92;
        if (from.equals("EUR") && to.equals("USD")) rate = 1.09;
        if (from.equals("USD") && to.equals("RUB")) rate = 95;
        if (from.equals("RUB") && to.equals("USD")) rate = 0.0105;
        if (from.equals(to)) rate = 1;

        double result = amount * rate;

        ModelAndView mav = new ModelAndView("result");
        mav.addObject("result", result);
        return mav;
    }
}

