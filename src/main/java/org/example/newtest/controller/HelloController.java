package org.example.newtest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

//@Controller
//@RequestMapping("/hello")
@RestController // 代替@Controller和@RequestMapping
public class HelloController {
    private Map<String, Object> model = new HashMap<String,Object>() ;

    @RequestMapping("/hello")
//    @ResponseBody
    public Map<String, Object> hello() {
        model.put("message", "Hello World!");
        model.put("status", "success");
        model.put("code", 200);
        model.put("data", null);
        model.put("sex","男");
        return model;
    }

}
