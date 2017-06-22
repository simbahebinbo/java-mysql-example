package com.research.demo.toolkit;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;


public class DBToolTest {
    private Logger log = LoggerFactory.getLogger(DBToolTest.class);

    @Test
    public void testInsertSomeWithParam(){
        log.info("测试插入: 有输入参数，插入成功");
        String sql = "insert into user(name, age) values(?, ?)";
        Object[] params=new Object[]{"张三", 18};

        int num = DBTool.insert(sql, params);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertSomeWithoutParam(){
        log.info("测试插入: 无输入参数，插入成功");
        String sql = "insert into user(name, age) values('张三', 20)";

        int num = DBTool.insert(sql);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertNoneWithParam(){
        log.info("测试插入: 有输入参数，插入失败");
        String sql = "insert into user(name, age) values(?, ?)";
        Object[] params=new Object[]{"张三", "十八"};

        int num = DBTool.insert(sql, params);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testInsertNoneWithoutParam(){
        log.info("测试插入: 无输入参数，插入失败");
        String sql = "insert into user(name, age) values('张三', 十八)";

        int num = DBTool.insert(sql);
        log.info("插入条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testBatchSomeWithParam(){
        log.info("测试批量: 有输入参数，批量成功");
        String sql = "insert into user(name, age) values(?, ?)";

        Object[][] params=new Object[5][];
        for(int i = 0; i < params.length; i++){
            params[i] = new Object[]{"tom"+i, 18+i};
        }

        int num[] = DBTool.batch(sql, params);

        if(num != null) {
            log.info("批量条数: ");
            for (int i: num) {
                log.info("" + num[i]);
            }
        } else {
            log.info("批量条数: 0");
        }
        log.info("测试结束");
    }

    @Test
    public void testBatchNoneWithParam(){
        log.info("测试批量: 有输入参数，批量失败");

        String sql = "insert into user(name, age) values(?, ?)";
        Object[][] params=new Object[5][];
        for(int i = 0; i < params.length; i++){
            params[i]=new Object[]{"tom"+i, "十八"+i};
        }

        int num[] = DBTool.batch(sql, params);
        if(num != null) {
            log.info("批量条数: ");
            for (int i: num) {
                log.info("" + num[i]);
            }
        } else {
            log.info("批量条数: 0");
        }
        log.info("测试结束");
    }


    @Test
    public void testUpdateSomeWithParam(){
        log.info("测试修改: 有输入参数，修改成功");
        String sql = "update user set name=? where age=?";
        Object[] params=new Object[]{"李四", 18};

        int num = DBTool.update(sql, params);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateSomeWithoutParam(){
        log.info("测试修改: 无输入参数，修改成功");
        String sql = "update user set name='王五' where age=18";

        int num = DBTool.update(sql);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateNoneWithParam(){
        log.info("测试修改: 有输入参数，修改失败");
        String sql = "update user set name=? where age=?";
        Object[] params=new Object[]{"张三", "十八"};

        int num = DBTool.update(sql, params);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testUpdateNoneWithoutParam(){
        log.info("测试修改: 无输入参数，修改失败");

        String sql = "update user set name='王五' where age=十八";

        int num = DBTool.update(sql);
        log.info("修改条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testSelectSomeWithParam(){
        log.info("测试查询: 有输入参数，有返回数据");
        String sql = "select name, age from user where name=?";
        Object[] params=new Object[]{"张三"};

        List<Map<String, Object>> results = DBTool.select(sql, params);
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

        List<Map<String, Object>> results = DBTool.select(sql);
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
        Object[] params=new Object[]{"乌有"};

        List<Map<String, Object>> results = DBTool.select(sql, params);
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

        List<Map<String, Object>> results = DBTool.select(sql);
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
        Object[] params=new Object[]{18};

        int num = DBTool.delete(sql, params);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteSomeWithoutParam(){
        log.info("测试删除: 无输入参数，删除成功");
        String sql = "delete from user where age=18";

        int num = DBTool.delete(sql);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteNoneWithParam(){
        log.info("测试删除: 有输入参数，删除失败");
        String sql = "delete from user where age=?";
        Object[] params=new Object[]{"十八"};

        int num = DBTool.delete(sql, params);
        log.info("删除条数: " + num);
        log.info("测试结束");
    }

    @Test
    public void testDeleteNoneWithoutParam(){
        log.info("测试删除: 无输入参数，删除失败");

        String sql = "delete from user where age=十八";

        int num = DBTool.delete(sql);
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
