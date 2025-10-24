package cn.mapway.bootstrap.service.config;

import cn.mapway.bootstrap.bean.JdbcConfig;
import cn.mapway.bootstrap.bean.TargetConfig;
import org.nutz.json.Json;
import org.nutz.lang.Files;

import java.io.File;

public class ConfigService {
    private static final String TARGET_CONFIG_FILE="/mapway/app.json";
    public static TargetConfig readTargetConfig() {

        File file = new File(TARGET_CONFIG_FILE);
        if (file.exists()) {
            TargetConfig targetConfig = Json.fromJson(TargetConfig.class, Files.read(file.getPath()));
            if(targetConfig == null) {
               return createNew();
            }
            else {
                return targetConfig;
            }
        }
        else{
            return createNew();
        }

    }

    private static TargetConfig createNew() {
        TargetConfig targetConfig = new TargetConfig();
        targetConfig.setTargetFile(TARGET_CONFIG_FILE);
        JdbcConfig jdbc = new JdbcConfig();
        jdbc.setDriver("org.postgresql.Driver");
        jdbc.setUrl("jdbc:postgresql://localhost:5432/mapway");
        jdbc.setUsername("postgres");
        jdbc.setPassword("postgres");
        targetConfig.setJdbc(jdbc);
        return targetConfig;
    }

}
