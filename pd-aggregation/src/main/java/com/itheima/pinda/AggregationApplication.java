package com.itheima.pinda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;
import com.itheima.pinda.controller.TransportController;
import com.itheima.pinda.controller.WebManagerController;
import com.itheima.pinda.service.impl.DriverServiceImpl;
import com.itheima.pinda.service.impl.TaskServiceImpl;
import com.itheima.pinda.service.impl.VehicleServiceImpl;
import com.itheima.pinda.service.impl.WebManagerServiceImpl;

/**
 * TMS系统聚合服务启动类
 *
 * @author pinda-tms
 */
@SpringBootApplication
@EnableFeignClients(basePackages = "com.itheima.pinda")
@ComponentScan(
        basePackages = "com.itheima.pinda",
        excludeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\.config\\.PermissionWebConfiguration"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\.interceptor\\.PermissionInterceptor"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\.service\\.impl\\..*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\..*\\.service\\.impl\\..*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\.resource\\.service\\.impl\\..*"),
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com\\.itheima\\.pinda\\.controller\\..*")
        }
)
@Import({TransportController.class, WebManagerController.class, VehicleServiceImpl.class, DriverServiceImpl.class, TaskServiceImpl.class, WebManagerServiceImpl.class})
@EnableDiscoveryClient
public class AggregationApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(AggregationApplication.class);
        app.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  品达TMS系统启动成功   ლ(´ڡ`ლ)ﾞ  \n"
                + "   ___       __   _      \n"
                + "  / __|     / _| | |__   \n"
                + "  \\__ \\    |  _| | '_ \\  \n"
                + "  |___/   _|_|_  |_.__/  \n"
                + "_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"| \n"
                + "\"`-0-0-'\"`-0-0-'\"`-0-0-' \n");
    }
}
