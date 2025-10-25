package com.sky;

import com.alibaba.fastjson.JSONObject;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.UnsupportedEncodingException;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/25 22:24
 */
@SpringBootTest
public class HttpClientTest {

    /**
     * 测试HttpClient发送GET请求
     * @throws IOException
     */
    @Test
    public void testGet() throws IOException {
        // 1. 创建httpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 2. 创建请求方式
        HttpGet httpGet = new HttpGet("http://localhost:8080/user/shop/status");
        // 3. 发送请求,同时获得返回数据
        CloseableHttpResponse response = httpClient.execute(httpGet);
        // 4. 获取请求后的返回状态码
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("statusCode = " + statusCode);
        // 5. 获取请求后返回的数据
        HttpEntity entity = response.getEntity();
        // 6. 解析返回的数据为字符串
        String body = EntityUtils.toString(entity);
        System.out.println(body);
        // 7. 关闭资源
        response.close();
        httpClient.close();
    }

    /**
     * 测试HttpClient发送POST请求
     * @throws Exception
     */
    @Test
    public void testPost() throws Exception {
        // 1. 创建httpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();
        // 2. 创建请求方式对象
        HttpPost httpPost = new HttpPost("http://localhost:8080/admin/employee/login");
        // 3. 快速构建json数据
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username","admin");
        jsonObject.put("password","123456");
        // 4. 创建请求体
        StringEntity stringEntity = new StringEntity(jsonObject.toString());
        // 5. 创建请求格式
        stringEntity.setContentEncoding("utf-8");
        stringEntity.setContentType("application/json");
        // 6. 将请求体放入请求方式对象中
        httpPost.setEntity(stringEntity);
        // 7. 发送请求,同时获取返回数据
        CloseableHttpResponse response = httpClient.execute(httpPost);
        // 8. 解析返回的数据
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println("状态码：" + statusCode);
        HttpEntity entity = response.getEntity();
        String body = EntityUtils.toString(entity);
        System.out.println("返回数据：" + body);
        // 8. 关闭资源
        response.close();
        httpClient.close();
    }
}
