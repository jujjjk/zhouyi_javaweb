package com.st85230132.demo2.dao;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoForMysql implements UserDao {

    // 数据库连接参数
    private static final String URL = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";         // 替换为你的数据库用户名
    private static final String PASSWORD = "123456";   // 替换为你的数据库密码

    // ✅ 这里改对了！方法名完全匹配接口
    @Override
    public String getUserPasswordByUsername(String userName) {
        return userName;
    }

    @Override
    public UserInfo getUserInfoByUserName(String userName) {

        // 使用 try-with-resources 自动关闭资源
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = conn.createStatement();
            String sql = "SELECT Username,password,user_state,email,age FROM user_table WHERE Username='";
            sql += userName + "'";
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("成功连接数据库，查询结果如下：");
            System.out.println("----------------------------------");

            UserInfo user = new UserInfo();
            // 遍历结果集
            while (rs.next()) {

                /*int id = rs.getInt("id");*/
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAge(rs.getInt("age"));
                user.setState(rs.getInt("user_state"));

                /* System.out.printf("ID: %d, 用户名: %s, 邮箱: %s%n", id, username, email);*/
            }

            return user;

        } catch (SQLException e) {
            System.err.println("数据库操作出错：");
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            System.err.println("找不到类库：");
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<UserInfo> getAllUsers() {
        List<UserInfo> users = new ArrayList<>();
        UserInfo zhangsan=new UserInfo();
        zhangsan.setUsername("zhangsan");
        zhangsan.setAge(13);

        UserInfo lisi=(new UserInfo());
        lisi.setUsername("lisi");
        lisi.setAge(13);
        users.add(zhangsan);
        users.add(lisi);
        return users;
    }

}