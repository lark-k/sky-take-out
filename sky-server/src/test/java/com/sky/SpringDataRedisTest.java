package com.sky;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * @Author 梁科
 * @Version 1.0
 * @ Date 2025/10/24 23:45
 */
//@SpringBootTest    不需要单元测试的时候就将该注解注释掉，这样每次启动程序就不再加载该单元测试类
public class SpringDataRedisTest {
    @Resource
    // 注入redisTemplate用于操作redis
    private RedisTemplate redisTemplate;

    @Test
    public void t1() {
        // 操作字符串
        ValueOperations valueOperations = redisTemplate.opsForValue();
        // 操作哈希
        HashOperations hashOperations = redisTemplate.opsForHash();
        // 操作列表
        ListOperations listOperations = redisTemplate.opsForList();
        // 操作无序集合
        SetOperations setOperations = redisTemplate.opsForSet();
        // 操作有序集合
        ZSetOperations zSetOperations = redisTemplate.opsForZSet();
        System.out.println(valueOperations);
        System.out.println(hashOperations);
        System.out.println(listOperations);
        System.out.println(setOperations);
        System.out.println(zSetOperations);
    }

    @Test
    public void testString() {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        // SET
        valueOperations.set("city", "北京");
        // GET
        System.out.println(valueOperations.get("city"));
        // SETEX
        valueOperations.set("codes", "12345", 60, TimeUnit.SECONDS);
        // SETNX
        valueOperations.setIfAbsent("hobby", "篮球");
    }

    @Test
    public void testHash() {
        HashOperations hashOperations = redisTemplate.opsForHash();
        // HSET
        hashOperations.put("peopleKeys", "name", "tom");
        hashOperations.put("peopleKeys", "age", 18);
        // HGET
        System.out.println(hashOperations.get("peopleKeys", "name"));
        System.out.println(hashOperations.get("peopleKeys", "age"));
        // HKEYS
        Set peopleKeys = hashOperations.keys("peopleKeys");
        System.out.println(peopleKeys);
        // HVALUES
        List peopleValues = hashOperations.values("peopleKeys");
        System.out.println(peopleValues);
        //HDEL
        hashOperations.delete("peopleKeys","age");
    }
    @Test
    public void testList(){
        ListOperations listOperations = redisTemplate.opsForList();
        listOperations.leftPush("myList","a");
        listOperations.leftPushAll("myList","b","c","d");
        Object o = listOperations.rightPop("myList");
        System.out.println(o);
        List myList = listOperations.range("myList", 0, -1);
        System.out.println(myList);
    }
    @Test
    public void testSet(){
        SetOperations setOperations = redisTemplate.opsForSet();
        // 增加集合
        setOperations.add("set1","a","b","c");
        setOperations.add("set2","b","c","d","e");
        // 交集
        Set intersect = setOperations.intersect("set1", "set2");
        System.out.println(intersect);
        // 并集
        Set union = setOperations.union("set1", "set2");
        System.out.println(union);
        // 删除集合中的元素
        setOperations.remove("set1","a","b");
    }
    @Test
    public void testZSet(){
        ZSetOperations zSetOperations = redisTemplate.opsForZSet();
        // 增加
        zSetOperations.add("zset1","red",10);
        zSetOperations.add("zset1","black",15);
        zSetOperations.add("zset1","yellow",8);
        zSetOperations.add("zset2","red",5);
        zSetOperations.add("zset2","green",10);
        // 输出
        zSetOperations.range("zset1",0,-1);
        // 交集
        zSetOperations.intersect("zset1","zset2");
        // 并集
        zSetOperations.union("zset1","zset2");
        // 删除
        zSetOperations.remove("set1","red","yellow");
    }
}
