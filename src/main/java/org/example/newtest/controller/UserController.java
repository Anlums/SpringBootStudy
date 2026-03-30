package org.example.newtest.controller;


import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class UserController {

    //test
    @RequestMapping("/demo1")
    public String demo1(@RequestParam(value = "id", required = false) Integer id,
                        @RequestParam(value = "name", required = false) String name,
                        Model model) {
        System.out.println("id: " + id + ", name: " + name);
        model.addAttribute("message", "你好");
        return "demo1";
    }

    //变量输出
    @RequestMapping("/demo2")
    public String demo2(Model model) {
        model.addAttribute("name","张三");
        return "thymeleaf语法";
    }

    //条件判断
    @RequestMapping("/demo3")
    public String demo3(Model model) {
        model.addAttribute("sex","男士");
        model.addAttribute("age","20");
        return "thymeleaf语法";
    }

    //迭代遍历
    @RequestMapping("/demo4")
    public String demmo4(Model model) {
        ArrayList<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");
        model.addAttribute("list",list);
        return "thymeleaf语法";
    }

    //域对象的获取
    @RequestMapping("/demo5")
    public String demo5(Model model,
                        HttpServletRequest request,
                        HttpSession session) {
        //request
        request.setAttribute("request","request-data");
        //session
        session.setAttribute("session1","session-data1");
        request.getSession().setAttribute("session2","session-data2");
        //application
        request.getServletContext().setAttribute("appName2","application-data2");
//        model.addAttribute("")
        return "thymeleaf语法";
    }
    //超链接
    @RequestMapping("/demo6")
    public String demo6(Model model) {



        return "thymeleaf语法";
    }
}
