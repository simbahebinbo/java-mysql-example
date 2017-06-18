package com.research.demo.toolkit;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.research.demo.toolkit.Config.*;

public class DBTool {
    private final String driver = DB_DRIVER;
    private final String url = DB_URL;
    private final String username = DB_USER;
    private final String password = DB_PASSWORD;
    private final String poolname = DB_POOL_NAME;
    private DBHelper dbh;

    public void init() {
        dbh = new DBHelper(driver, url, username, password, poolname);
    }

    public int insert(String sql) {
        return execute(sql);
    }

    public int insert(String sql, Object... params) {
        return execute(sql, params);
    }

    public int update(String sql) {
        return execute(sql);
    }

    public int update(String sql, Object... params) {
        return execute(sql, params);
    }

    public int delete(String sql) {
        return execute(sql);
    }

    public int delete(String sql, Object... params) {
        return execute(sql, params);
    }

    public List<Map<String, Object>> select(String sql) {
        List<Map<String, Object>> results = new ArrayList<>();
        try {
            results = dbh.query(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public List<Map<String, Object>> select(String sql, Object... params) {
        List<Map<String, Object>> results = new ArrayList<>();
        try {
            results = dbh.query(sql, params);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    private int execute(String sql) {
        int rowNum = 0;

        try {
            rowNum = dbh.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowNum;
    }

    private int execute(String sql, Object... params) {
        int rowNum = 0;

        try {
            rowNum = dbh.execute(sql, params);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowNum;
    }
}
