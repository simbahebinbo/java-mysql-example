package com.research.demo.toolkit;

import org.junit.Before;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;


public class DBToolTest {
    private Logger log = LoggerFactory.getLogger(DBToolTest.class);
    private DBTool dbt;

    @Before
    public void init() {
        dbt = new DBTool();
        dbt.init();
    }


    @Test
    public void testInsertSomeWithParam(){
        log.info("测试插入: 有输入参数，插入成功");
        String sql = "insert into user(name, age) values(?, ?)";

        int num = dbt.insert(sql, "张三", 18);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertSomeWithoutParam(){
        log.info("测试插入: 无输入参数，插入成功");
        String sql = "insert into user(name, age) values('张三', 20)";

        int num = dbt.insert(sql);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertNoneWithParam(){
        log.info("测试插入: 有输入参数，插入失败");
        String sql = "insert into user(name, age) values(?, ?)";

        int num = dbt.insert(sql, "张三", "十八");
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertNoneWithoutParam(){
        log.info("测试插入: 无输入参数，插入失败");
        String sql = "insert into user(name, age) values('张三', 十八)";

        int num = dbt.insert(sql);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }


    @Test
    public void testUpdateSomeWithParam(){
        log.info("测试修改: 有输入参数，修改成功");
        String sql = "update user set name=? where age=?";

        int num = dbt.update(sql, "李四", 18);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateSomeWithoutParam(){
        log.info("测试修改: 无输入参数，修改成功");
        String sql = "update user set name='王五' where age=18";

        int num = dbt.update(sql);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateNoneWithParam(){
        log.info("测试修改: 有输入参数，修改失败");
        String sql = "update user set name=? where age=?";

        int num = dbt.update(sql, "张三", "十八");
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateNoneWithoutParam(){
        log.info("测试修改: 无输入参数，修改失败");

        String sql = "update user set name='王五' where age=十八";

        int num = dbt.update(sql);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testSelectSomeWithParam(){
        log.info("测试查询: 有输入参数，有返回数据");
        String sql = "select name, age from user where name=?";

        List<Map<String, Object>> results = dbt.select(sql, "张三");
        for (Map<String, Object> result: results) {
            for (Map.Entry entry: result.entrySet()) {
                log.info("键: " + entry.getKey().toString());
                log.info("值: " + entry.getValue().toString());
            }
        }
        log.info("测试结束");
    }

    @Test
    public void testSelectSomeWithoutParam(){
        log.info("测试查询: 无输入参数，有返回数据");
        String sql = "select name, age from user where name='张三'";

        List<Map<String, Object>> results = dbt.select(sql);
        for (Map<String, Object> result: results) {
            for (Map.Entry entry: result.entrySet()) {
                log.info("键: " + entry.getKey().toString());
                log.info("值: " + entry.getValue().toString());
            }
        }
        log.info("测试结束");
    }

    @Test
    public void testSelectNoneWithParam(){
        log.info("测试查询: 有输入参数，没有数据时");
        String sql = "select name, age from user where name=?";

        List<Map<String, Object>> results = dbt.select(sql, "乌有");
        for (Map<String, Object> result: results) {
            for (Map.Entry entry: result.entrySet()) {
                log.info("键: " + entry.getKey().toString());
                log.info("值: " + entry.getValue().toString());
            }
        }
        log.info("测试结束");
    }

    @Test
    public void testSelectNoneWithoutParam(){
        log.info("测试查询: 无输入参数，没有数据时");
        String sql = "select name, age from user where name='乌有'";

        List<Map<String, Object>> results = dbt.select(sql);
        for (Map<String, Object> result: results) {
            for (Map.Entry entry: result.entrySet()) {
                log.info("键: " + entry.getKey().toString());
                log.info("值: " + entry.getValue().toString());
            }
        }
        log.info("测试结束");
    }

    @Test
    public void testDeleteSomeWithParam(){
        log.info("测试删除: 有输入参数，删除成功");
        String sql = "delete from user where age=?";

        int num = dbt.update(sql, 18);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteSomeWithoutParam(){
        log.info("测试删除: 无输入参数，删除成功");
        String sql = "delete from user where age=18";

        int num = dbt.update(sql);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteNoneWithParam(){
        log.info("测试删除: 有输入参数，删除失败");
        String sql = "delete from user where age=?";

        int num = dbt.update(sql, "十八");
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteNoneWithoutParam(){
        log.info("测试删除: 无输入参数，删除失败");

        String sql = "delete from user where age=十八";

        int num = dbt.delete(sql);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testpressure() {
        log.info("压力测试开始");
        for (int i = 0; i < 1000; i++) {
            testInsertSomeWithParam();
            testInsertSomeWithoutParam();
            testUpdateNoneWithParam();
            testUpdateNoneWithoutParam();
            testSelectNoneWithParam();
            testSelectNoneWithoutParam();
            testDeleteNoneWithParam();
            testDeleteNoneWithoutParam();
        }
        log.info("压力测试结束");
    }
}
