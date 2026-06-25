package com.st85230132.demo2.dao;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository("mysqlUserDao")
public class UserDaoForMysqlJdbcTemplete implements UserDao {

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
    private void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public DataSourceTransactionManager getTxManager() {
        return txManager;
    }

    public void setTxManager(DataSourceTransactionManager txManager) {
        this.txManager = txManager;
    }

    @Autowired
    private DataSourceTransactionManager txManager;
    private JdbcTemplate jdbcTemplate;

    @Override
    public String getUserPasswordByUsername(String userName) {
        return "";
    }

    public TransactionTemplate getTransactionTemplate() {
        return transactionTemplate;
    }

    public void setTransactionTemplate(TransactionTemplate transactionTemplate) {
        this.transactionTemplate = transactionTemplate;
    }

    @Autowired
    private TransactionTemplate transactionTemplate;

    public UserInfo getUserInfoByUserName(String userName){
        String sql = "SELECT Username,password,user_state,email,age " +
                "FROM user_table WHERE Username=?";

        Object[] params = {userName,"1234"};
        UserInfoMapper mapper = new UserInfoMapper();
        List<UserInfo> users= jdbcTemplate.query(sql,params,mapper);

        System.out.println("this.txManger.commit(ts);");
        return null!=users && !users.isEmpty()?users.get(0):null;
    }

    public UserInfo getUserInfoByUserName_for_demo_2(String userName) {
       UserInfo user= this.transactionTemplate.execute(new  TransactionCallback<UserInfo>() {

            @Override
            public UserInfo doInTransaction(TransactionStatus status) {
                String sql = "SELECT Username,password,user_state,email,age " +
                        "FROM user_table WHERE Username=?";

                Object[] params = {userName,"1234"};
                UserInfoMapper mapper = new UserInfoMapper();
                List<UserInfo> users= jdbcTemplate.query(sql,params,mapper);

                System.out.println("this.txManger.commit(ts);");
                return null!=users && !users.isEmpty()?users.get(0):null;
            }

        });
        return user;
    }


    //@Override
    public UserInfo getUserInfoByUserName_for_demo(String userName) {

        TransactionDefinition tf = new DefaultTransactionDefinition();
        TransactionStatus ts = this.txManager.getTransaction(tf);

          try{
              String sql = "SELECT Username,password,user_state,email,age " +
                  "FROM user_table WHERE Username=?";

              Object[] params = {userName,"1234"};
              UserInfoMapper mapper = new UserInfoMapper();
              List<UserInfo> users= this.jdbcTemplate.query(sql,params,mapper);
              this.txManager.commit(ts);
              System.out.println("this.txManger.commit(ts);");
              return null!=users && !users.isEmpty()?users.get(0):null;
          }
          catch (Exception ex) {
              System.out.println(ex.getMessage());
              this.txManager.rollback(ts);
              return null;
          }
       // sql += userName + "'";


    }

    @Override
    public List<UserInfo> getAllUsers() {
        String sql = "SELECT Username,password,user_state,email,age " +
                "FROM user_table";
       // UserInfoMapper mapper = new UserInfoMapper();

        List<UserInfo> users= this.jdbcTemplate.query(sql,new RowMapper<UserInfo>(){
            @Override
            public UserInfo mapRow(ResultSet rs, int rowNum) throws SQLException {
                UserInfo user = new UserInfo();
                // 遍历结果集
                /*int id = rs.getInt("id");*/
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAge(rs.getInt("age"));
                user.setState(rs.getInt("user_state"));
                // System.out.printf("ID: %d, 用户名: %s, 邮箱: %s%n", id, username, email);

                return user;
            }
        });
        return users;
    }
    class UserInfoMapper implements RowMapper<UserInfo> {
        @Override
        public UserInfo mapRow(ResultSet rs, int rowNum) throws SQLException {
            UserInfo user = new UserInfo();
            // 遍历结果集
                /*int id = rs.getInt("id");*/
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setAge(rs.getInt("age"));
                user.setState(rs.getInt("user_state"));
                // System.out.printf("ID: %d, 用户名: %s, 邮箱: %s%n", id, username, email);

            return user;
        }
    }
}
