package cn.mapway.bootstrap.bean;

import lombok.Data;

/**
 * 目标的配置信息
 */
@Data
public class TargetConfig {
    String targetFile;
    JdbcConfig jdbc;
}
