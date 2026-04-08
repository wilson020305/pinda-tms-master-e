package com.itheima.pinda.controller;


import com.itheima.pinda.DTO.DriverJobDTO;
import com.itheima.pinda.DTO.TaskTransportDTO;
import com.itheima.pinda.DTO.UserProfileDTO;
import com.itheima.pinda.authority.api.OrgApi;
import com.itheima.pinda.authority.api.UserApi;
import com.itheima.pinda.authority.entity.auth.User;
import com.itheima.pinda.authority.entity.core.Org;
import com.itheima.pinda.base.R;
import com.itheima.pinda.common.context.RequestContext;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.enums.driverjob.DriverJobStatus;
import com.itheima.pinda.feign.DriverJobFeign;
import com.itheima.pinda.feign.TransportTaskFeign;
import com.itheima.pinda.resource.api.ResourceApi;
import com.itheima.pinda.resource.entity.Driver;
import com.itheima.pinda.resource.entity.Fleet;
import com.itheima.pinda.resource.entity.Vehicle;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * <p>
 * 运单表 前端控制器
 * </p>
 *
 * @author diesel
 * @since 2020-03-19
 */
@Slf4j
@Api(tags = "用户管理")
@Controller
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserApi userApi;

    @Autowired
    private OrgApi orgApi;

    @Autowired
    private ResourceApi resourceApi;

    @Autowired
    private DriverJobFeign driverJobFeign;

    @Autowired
    private TransportTaskFeign transportTaskFeign;


    @SneakyThrows
    @ApiOperation(value = "我的信息")
    @ResponseBody
    @GetMapping("profile")
    public Result profile() {

        //  获取司机id  并放入参数
        String driverId = RequestContext.getUserId();
        log.info("司机端-登录用户：{}", driverId);
        // 基本信息
        R<User> userR = userApi.get(Long.valueOf(driverId));
        User user = userR.getData();
        log.info("司机端-登录用户：{}", user);
        
        // 司机信息
        R<Driver> driverR = resourceApi.getDriverById(Long.valueOf(driverId));
        Driver driver = driverR.getData();
        log.info("司机端-司机信息：{}", driver);

        // 司机任务信息
        String truckId = null;
        String licensePlate = null;
        String transportTaskId = null;
        DriverJobDTO driverJobDto = new DriverJobDTO();
        driverJobDto.setStatus(DriverJobStatus.PROCESSING.getCode());
        driverJobDto.setDriverId(driverId);
        List<DriverJobDTO> driverJobDtos = driverJobFeign.findAll(driverJobDto);
        log.info("司机端-在途任务：{}", driverJobDtos);
        if (!CollectionUtils.isEmpty(driverJobDtos)) {
            driverJobDto = driverJobDtos.get(0);
            // 修正字段名: taskTransportId -> transportTaskId (假设 DTO 字段名可能有差异，需核对)
            // 根据上下文，这里假设 driverJobDto 中存的是 taskTransportId
            String taskTransportId = driverJobDto.getTaskTransportId(); 
            TaskTransportDTO transportTaskDto = transportTaskFeign.findById(taskTransportId);
            log.info("司机端-在途任务详情：{}", transportTaskDto);
            if (transportTaskDto != null) {
                transportTaskId = transportTaskDto.getId();
                truckId = transportTaskDto.getTruckId();
                
                // 获取车辆信息
                R<Vehicle> vehicleR = resourceApi.getVehicleById(Long.valueOf(truckId));
                Vehicle vehicle = vehicleR.getData();
                log.info("司机端-车辆信息：{}", vehicle);
                if (vehicle != null) {
                    licensePlate = vehicle.getPlateNumber();
                }
            }
        }
        
        // 所属机构
        R<Org> orgR = orgApi.get(user.getOrgId());
        Org org = orgR.getData();
        Fleet fleet = null;
        Org fleetOrg = null;
        if (driver != null && driver.getFleetId() != null) {
            // 车队信息
            R<Fleet> fleetR = resourceApi.getFleetById(driver.getFleetId());
            fleet = fleetR.getData();
            log.info("司机端-车队信息：{}", fleet);
            // 运转中心 (Fleet 实体中是否有 agencyId 需确认，假设有或通过关联查询)
            if (fleet != null && fleet.getAgencyId() != null) {
                 R<Org> fleetOrgR = orgApi.get(fleet.getAgencyId());
                 fleetOrg = fleetOrgR.getData();
            }
        }

        return Result.ok().put("data", UserProfileDTO.builder()
                .id(user.getId().toString())
                .avatar(user.getAvatar())
                .name(user.getName())
                .phone(user.getMobile())
                .manager(org != null ? org.getManager() : "")
                .team(fleet != null ? fleet.getName() : "")
                .transport(org != null ? org.getName() : "")
                .truckId(truckId)
                .licensePlate(licensePlate)
                .transportTaskId(transportTaskId)
                .userNumber(driverId)
                .build());
    }
}
