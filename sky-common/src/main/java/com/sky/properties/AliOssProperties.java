package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component      // 注入到ioc容器中
@ConfigurationProperties(prefix = "sky.alioss") //读取配置文件中的信息
@Data
public class AliOssProperties {
    // 将阿里云oos需要的属性封装到类中，通过读取配置文件赋值，然后注入到ioc容器中
    private String endpoint;
    private String accessKeyId;
    private String accessKeySecret;
    private String bucketName;
}
