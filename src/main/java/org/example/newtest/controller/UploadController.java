package org.example.newtest.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UploadController {

    Map<String, Object> model = new HashMap<String,Object>() ;
    @RequestMapping("/upload")
    public Map<String, Object> upload(@RequestParam("attach") MultipartFile file) throws  Exception{
        //默认文件大小最大为10MB，可以在application.properties中修改
        System.out.println("=== 文件上传了 ===");
        //处理文件
        System.out.println("文件原名称： " + file.getOriginalFilename());
        System.out.println("文件类型： " + file.getContentType());

        //保存到硬盘
        file.transferTo(new File("D:/杂文/" + file.getOriginalFilename()));
        model.put("message", "上传成功！");
        return model;
    }
}
