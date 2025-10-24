package cn.mapway.bootstrap.bean;

import lombok.Data;

@Data
public class JdbcConfig {
    String driver;
    String url;
    String username;
    String password;
}
