package com.lyj.controller;

import com.lyj.pojo.Result;
import com.lyj.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@Slf4j
public class UploadController {
    @Autowired
    private AliOSSUtils ossUtils;

    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws IOException {
        log.info("开始上传文件{}",image.getOriginalFilename());
        log.info("文件大小为{}",image.getSize());

        String url = ossUtils.upload(image);

        return Result.success(url);
    }
}
