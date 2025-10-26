package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;
import com.sky.mapper.UserMapper;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/26 17:24
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Resource
    private WeChatProperties weChatProperties;
    private static final String url = "https://api.weixin.qq.com/sns/jscode2session";
    @Resource
    private UserMapper userMapper;

    /**
     * 用户登录
     *
     * @param userLoginDTO
     * @return
     */
    @Override
    public User login(UserLoginDTO userLoginDTO) {
        // 向微信小程序服务器发送请求得到openid
        Map<String, String> paramMap = new HashMap<>();
        paramMap.put("appid", weChatProperties.getAppid());
        paramMap.put("secret", weChatProperties.getSecret());
        paramMap.put("js_code", userLoginDTO.getCode());
        paramMap.put("grant_type", "authorization_code");
        // 通过HttpClient向微信小程序服务端发送请求，得到json字符串类型的数据
        String json = HttpClientUtil.doGet(url, paramMap);
        // 将json字符串转换为json对象，比较容易获取其中的openid
        JSONObject jsonObject = JSON.parseObject(json);
        // 拿到openid
        String openId = jsonObject.getString("openid");
        log.info("openId = {}", openId);
        // 通过openid查找user表，如果存在用户，则直接返回，如果不存在，则注册后再返回
        User user = userMapper.getByOpenId(openId);
        if (user == null) {
            user = User.builder()
                    .openid(openId)
                    .createTime(LocalDateTime.now())
                    .build();
            // 保存到数据库后需要将自增主键id返回给user对象
            userMapper.save(user);
        }
        return user;
    }
}
