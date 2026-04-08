package com.itheima.pinda.controller;

import com.itheima.pinda.base.R;
import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.base.Captcha;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * 验证码控制器
 * 
 * @author pinda-tms
 */
@Slf4j
@RestController
@RequestMapping("/authority/anno")
public class CaptchaController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 生成验证码
     * 
     * @param key 验证码唯一标识
     * @param response HTTP响应
     * @throws IOException IO异常
     */
    @GetMapping(value = "/captcha", produces = "image/png")
    public void captcha(@RequestParam(value = "key") String key, HttpServletResponse response) throws IOException {
        log.info("生成验证码，key: {}", key);
        
        // 设置响应头
        response.setContentType(MediaType.IMAGE_PNG_VALUE);
        response.setHeader(HttpHeaders.PRAGMA, "No-cache");
        response.setHeader(HttpHeaders.CACHE_CONTROL, "No-cache");
        response.setDateHeader(HttpHeaders.EXPIRES, 0L);

        // 创建算术验证码
        Captcha captcha = new ArithmeticCaptcha(115, 42);
        captcha.setCharType(2);
        
        // 获取验证码文本
        String captchaText = captcha.text();
        log.info("验证码文本: {}", captchaText);
        
        // 将验证码存储到Redis，设置5分钟过期
        String redisKey = "captcha:" + key;
        redisTemplate.opsForValue().set(redisKey, captchaText.toLowerCase(), 5, TimeUnit.MINUTES);
        
        // 输出验证码图片
        captcha.out(response.getOutputStream());
    }

    /**
     * 验证验证码
     * 
     * @param key 验证码唯一标识
     * @param code 用户输入的验证码
     * @return 验证结果
     */
    @GetMapping("/check")
    public R<Boolean> check(@RequestParam(value = "key") String key, @RequestParam(value = "code") String code) {
        log.info("验证验证码，key: {}, code: {}", key, code);
        
        if (code == null || code.trim().isEmpty()) {
            return R.fail("请输入验证码");
        }
        
        // 从Redis获取验证码
        String redisKey = "captcha:" + key;
        String storedCode = redisTemplate.opsForValue().get(redisKey);
        
        if (storedCode == null) {
            return R.fail("验证码已过期");
        }
        
        // 比对验证码（忽略大小写）
        if (!code.trim().toLowerCase().equals(storedCode)) {
            return R.fail("验证码不正确");
        }
        
        // 验证通过，删除Redis中的验证码
        redisTemplate.delete(redisKey);
        
        return R.success(true);
    }
}
