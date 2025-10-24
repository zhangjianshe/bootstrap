package cn.mapway.bootstrap.module;

import cn.mapway.bootstrap.bean.TargetConfig;
import cn.mapway.bootstrap.service.config.ConfigService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.nutz.dao.Dao;
import org.nutz.ioc.loader.annotation.Inject;
import org.nutz.ioc.loader.annotation.IocBean;
import org.nutz.lang.util.NutMap;
import org.nutz.mvc.adaptor.JsonAdaptor;
import org.nutz.mvc.annotation.AdaptBy;
import org.nutz.mvc.annotation.At;
import org.nutz.mvc.annotation.Ok;
import org.nutz.mvc.annotation.Param;

/**
 * 配置模块
 */
@Api("config")
@At("/config")
@IocBean
@Ok("json:full")
public class ConfigModule {

    @Inject
    Dao dao;

    @ApiOperation(value = "获取用户总数", notes = "获取用户总数", httpMethod = "GET", response = Long.class)
    @Ok("raw")
    @At
    public long count() {
        //return dao.count(User.class);
        return 0;
    }

    @ApiOperation(value = "获取配置信息", notes = "", httpMethod = "GET")
    @At
    public NutMap query() {
        TargetConfig config = ConfigService.readTargetConfig();
        return new NutMap("ok", true).setv("data", config);
    }

    @ApiOperation(value = "保存配置信息", notes = "", httpMethod = "POST")
    @At
    @AdaptBy(type= JsonAdaptor.class)
    public NutMap save(TargetConfig config) {
        TargetConfig config1 = ConfigService.writeConfig(config);
        if (config1 != null) {
            return new NutMap("ok", true).setv("data", config);
        } else {
            return new NutMap("ok", false).setv("message", "写入数据错误");
        }
    }
    
    /*@At
    @POST
    public NutMap add(@Param("..")User user) {
        if (Strings.isBlank(user.getName()))
            return new NutMap("ok", false);
        dao.insert(user);
        return new NutMap("ok", true).setv("data", user);
    }*/
    
   /* @At
    @POST
    public NutMap delete(long id) {
        dao.clear(User.class, Cnd.where("id", "=", id));
        return new NutMap("ok", true);
    }*/
    
   /* @At
    @POST
    @AdaptBy(type=JsonAdaptor.class)
    public NutMap update(@Param("..")User user) {
        dao.update(user);
        return new NutMap("ok", true);
    }*/
}
