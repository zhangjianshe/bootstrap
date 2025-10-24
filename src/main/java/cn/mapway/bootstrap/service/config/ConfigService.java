package cn.mapway.bootstrap.service.config;

import cn.mapway.bootstrap.bean.JdbcConfig;
import cn.mapway.bootstrap.bean.TargetConfig;
import lombok.extern.slf4j.Slf4j;
import org.nutz.json.Json;
import org.nutz.json.JsonFormat;
import org.nutz.lang.Files;
import org.nutz.lang.Strings;

import java.io.File;

@Slf4j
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

    public static TargetConfig writeConfig(TargetConfig config) {
        if(config == null) {
            log.warn("config is null");
            return null;
        }
        if(Strings.isBlank(config.getTargetFile())) {
            log.warn("target file is blank");
            return null;
        }
        Files.write(config.getTargetFile(), Json.toJson(config, JsonFormat.full()));
        return config;
    }
}
