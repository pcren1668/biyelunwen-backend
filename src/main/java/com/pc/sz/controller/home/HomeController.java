package com.pc.sz.controller.home;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

/**
 * @author 焱宣
 * @Description
 * @create 2022-02-07 15:13
 */
@RestController
public class HomeController {

    @GetMapping(value = {"/home","/api"})
    public ModelAndView home() {
        return new ModelAndView("redirect:/swagger-ui/");
    }
}
