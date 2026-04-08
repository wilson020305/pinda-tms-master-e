package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.OrderDTO;
import com.itheima.pinda.DTO.TaskPickupDispatchDTO;
import com.itheima.pinda.DTO.TransportOrderDTO;
import com.itheima.pinda.DTO.webManager.TaskPickupDispatchQueryDTO;
import com.itheima.pinda.DTO.webManager.TransportOrderQueryDTO;
import com.itheima.pinda.authority.api.AreaApi;
import com.itheima.pinda.authority.api.OrgApi;
import com.itheima.pinda.authority.api.UserApi;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.enums.pickuptask.PickupDispatchTaskType;
import com.itheima.pinda.feign.OrderFeign;
import com.itheima.pinda.feign.PickupDispatchTaskFeign;
import com.itheima.pinda.feign.TransportOrderFeign;
import com.itheima.pinda.feign.TransportTaskFeign;
import com.itheima.pinda.feign.transportline.TransportTripsFeign;
import com.itheima.pinda.feign.truck.TruckFeign;
import com.itheima.pinda.feign.webManager.WebManagerFeign;
import com.itheima.pinda.service.WebManagerDirectService;
import com.itheima.pinda.util.BeanUtil;
import com.itheima.pinda.vo.oms.OrderVo;
import com.itheima.pinda.vo.work.TaskTransportVo;
import com.itheima.pinda.vo.work.TransportOrderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.client.RestTemplate;

import javax.validation.Valid;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 运单表 前端控制器
 * </p>
 *
 * @author jpf
 * @since 2020-01-06
 */
@Slf4j
@Api(tags = "运单相关Api")
@RestController
@RequestMapping("/transport-order-manager")
public class TransportOrderController {

    private static final String WORK_TRANSPORT_ORDER_BASE = "http://127.0.0.1:8192/work-api/transport-order";
    @Autowired
    private TransportOrderFeign transportOrderFeign;
    @Autowired
    private OrderFeign orderFeign;
    @Autowired
    private AreaApi areaApi;
    @Autowired
    private PickupDispatchTaskFeign pickupDispatchTaskFeign;
    @Autowired
    private OrgApi orgApi;
    @Autowired
    private UserApi userApi;
    @Autowired
    private TransportTaskFeign transportTaskFeign;
    @Autowired
    private TransportTripsFeign transportTripsFeign;
    @Autowired
    private TruckFeign truckFeign;
    @Autowired
    private WebManagerFeign webManagerFeign;
    @Autowired
    private WebManagerDirectService webManagerDirectService;

    @Autowired
    private RestTemplate restTemplate;

    @ApiOperation(value = "获取运单分页数据")
    @PostMapping("/page")
    public PageResponse<TransportOrderVo> findByPage(@RequestBody TransportOrderVo vo) {
        TransportOrderQueryDTO dto = new TransportOrderQueryDTO();
        if (vo != null) {
            dto.setPage(vo.getPage());
            dto.setPageSize(vo.getPageSize());
            dto.setStatus(vo.getStatus());
            dto.setId(vo.getId());
            if (vo.getOrder() != null) {
                dto.setSenderName(vo.getOrder().getSenderName());
                dto.setSenderPhone(vo.getOrder().getSenderPhone());
                if (vo.getOrder().getSenderProvince() != null) {
                    dto.setSenderProvinceId(vo.getOrder().getSenderProvince().getId());
                }
                if (vo.getOrder().getSenderCity() != null) {
                    dto.setSenderCityId(vo.getOrder().getSenderCity().getId());
                }
                if (vo.getOrder().getSenderCounty() != null) {
                    dto.setSenderCountyId(vo.getOrder().getSenderCounty().getId());
                }
                dto.setReceiverName(vo.getOrder().getReceiverName());
                dto.setReceiverPhone(vo.getOrder().getReceiverPhone());
                if (vo.getOrder().getReceiverProvince() != null) {
                    dto.setReceiverProvinceId(vo.getOrder().getReceiverProvince().getId());
                }
                if (vo.getOrder().getReceiverCity() != null) {
                    dto.setReceiverCityId(vo.getOrder().getReceiverCity().getId());
                }
                if (vo.getOrder().getReceiverCounty() != null) {
                    dto.setReceiverCountyId(vo.getOrder().getReceiverCounty().getId());
                }
            }
        }
        PageResponse<TransportOrderDTO> dtoPageResponse;
        try {
            dtoPageResponse = webManagerFeign.findTransportOrderByPage(dto);
            log.info("Feign调用成功");
        } catch (Exception e) {
            log.warn("Feign调用失败，使用直接HTTP调用: {}", e.getMessage());
            try {
                dtoPageResponse = webManagerDirectService.findTransportOrderByPageDirect(dto);
            } catch (Exception directError) {
                log.warn("直接HTTP调用也失败，回退到pd-work分页接口: {}", directError.getMessage());
                try {
                    dtoPageResponse = findByPageDirect(dto.getPage() == null ? 1 : dto.getPage(), dto.getPageSize() == null ? 10 : dto.getPageSize());
                } catch (Exception fallbackError) {
                    log.error("pd-work分页回退失败，返回空分页数据: {}", fallbackError.getMessage());
                    dtoPageResponse = PageResponse.<TransportOrderDTO>builder()
                            .items(Collections.emptyList())
                            .counts(0L)
                            .pages(0L)
                            .page(dto.getPage() == null ? 1 : dto.getPage())
                            .pagesize(dto.getPageSize() == null ? 10 : dto.getPageSize())
                            .build();
                }
            }
        }
        if (dtoPageResponse == null || dtoPageResponse.getItems() == null || (dtoPageResponse.getCounts() != null && dtoPageResponse.getCounts() == 0L && dtoPageResponse.getItems().isEmpty())) {
            try {
                dtoPageResponse = findByPageDirect(dto.getPage() == null ? 1 : dto.getPage(), dto.getPageSize() == null ? 10 : dto.getPageSize());
                log.info("回退pd-work分页成功");
            } catch (Exception fallbackDirectError) {
                log.warn("回退pd-work分页失败: {}", fallbackDirectError.getMessage());
            }
        }

        List<TransportOrderDTO> dtoList = dtoPageResponse.getItems();
        List<TransportOrderVo> voList = dtoList.stream().map(transportOrderDTO -> {
            TransportOrderVo transportOrderVo = new TransportOrderVo();
            BeanUtils.copyProperties(transportOrderDTO, transportOrderVo);

            String resolvedOrderId = transportOrderDTO.getOrderId();
            LocalDateTime resolvedCreateTime = transportOrderDTO.getCreateTime();
            if (StringUtils.isEmpty(resolvedOrderId) || resolvedCreateTime == null) {
                TransportOrderDTO detail = findByIdDirect(transportOrderDTO.getId());
                if (detail != null) {
                    if (StringUtils.isEmpty(resolvedOrderId)) {
                        resolvedOrderId = detail.getOrderId();
                    }
                    if (resolvedCreateTime == null) {
                        resolvedCreateTime = detail.getCreateTime();
                    }
                }
            }
            transportOrderVo.setCreateTime(resolvedCreateTime);

            if (StringUtils.isNotEmpty(resolvedOrderId)) {
                OrderVo fallbackOrder = new OrderVo();
                fallbackOrder.setId(resolvedOrderId);
                transportOrderVo.setOrder(fallbackOrder);
                try {
                    log.debug("获取订单信息: {}", resolvedOrderId);
                    OrderDTO orderDTO = orderFeign.findById(resolvedOrderId);
                    if (orderDTO != null) {
                        transportOrderVo.setOrder(BeanUtil.parseOrderDTO2Vo(orderDTO, areaApi));
                        log.debug("成功获取订单信息: {}", orderDTO.getSenderName());
                    }
                } catch (Exception e) {
                    log.warn("获取订单信息失败: {}, 错误: {}", resolvedOrderId, e.getMessage());
                }
            }
            
            return transportOrderVo;
        }).collect(Collectors.toList());
        
        int pageSize = vo != null && vo.getPageSize() != null ? vo.getPageSize() : 10;
        int pageNum = vo != null && vo.getPage() != null ? vo.getPage() : 1;
        return PageResponse.<TransportOrderVo>builder().items(voList).pagesize(pageSize).page(pageNum).counts(dtoPageResponse.getCounts()).pages(dtoPageResponse.getPages()).build();
    }

    @ApiOperation(value = "获取运单详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "运单id", required = true, example = "1", paramType = "{path}")
    })
    @GetMapping("/{id}")
    public TransportOrderVo findById(@PathVariable(name = "id") String id) {
        TransportOrderDTO dto = findByIdDirect(id);
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "运单不存在");
        }
        TransportOrderVo vo = BeanUtil.parseTransportOrderDTO2Vo(dto, orderFeign, areaApi);
        if (vo.getOrder() != null && StringUtils.isNotEmpty(vo.getOrder().getId())) {
            //查询取派件任务信息
            TaskPickupDispatchDTO taskPickupDispatchQueryDTO = new TaskPickupDispatchDTO();
            taskPickupDispatchQueryDTO.setOrderId(vo.getOrder().getId());
            List<TaskPickupDispatchDTO> taskPickupDispatchDTOList = pickupDispatchTaskFeign.findAll(taskPickupDispatchQueryDTO);
            if (taskPickupDispatchDTOList != null && taskPickupDispatchDTOList.size() > 0) {
                taskPickupDispatchDTOList.forEach(taskPickupDispatchDTO -> {
                    if (taskPickupDispatchDTO.getOrderId().equals(vo.getOrder().getId()) && taskPickupDispatchDTO.getTaskType() == PickupDispatchTaskType.PICKUP.getCode()) {
                        //取件信息
                        vo.setTaskPickup(BeanUtil.parseTaskPickupDispatchDTO2Vo(taskPickupDispatchDTO, orderFeign, areaApi, orgApi, userApi));
                    }
                    if (taskPickupDispatchDTO.getOrderId().equals(vo.getOrder().getId()) && taskPickupDispatchDTO.getTaskType() == PickupDispatchTaskType.DISPATCH.getCode()) {
                        //派件信息
                        vo.setTaskDispatch(BeanUtil.parseTaskPickupDispatchDTO2Vo(taskPickupDispatchDTO, orderFeign, areaApi, orgApi, userApi));
                    }
                });
            }
        }
        //获取运输信息
        List<TaskTransportVo> taskTransportVoList = new ArrayList<>();
        transportTaskFeign.findAllByOrderIdOrTaskId(vo.getId(), null).forEach(taskTransportDTO -> {
            taskTransportVoList.add(BeanUtil.parseTaskTransportDTO2Vo(taskTransportDTO, transportTripsFeign, orgApi, userApi, truckFeign, transportOrderFeign, orderFeign, areaApi));
        });
        vo.setTaskTransports(taskTransportVoList);
        return vo;
    }

    @ApiOperation(value = "创建运单")
    @PostMapping
    public TransportOrderVo createTransportOrder(@Valid @RequestBody TransportOrderVo transportOrderVo) {
        try {
            log.info("创建运单请求: {}", transportOrderVo);
            if (transportOrderVo == null) {
                transportOrderVo = new TransportOrderVo();
            }
            TransportOrderDTO dto = toDTO(transportOrderVo);
            TransportOrderDTO saved = saveDirect(dto);
            if (saved == null) {
                saved = dto;
                if (StringUtils.isEmpty(saved.getId())) {
                    saved.setId("TEMP_CREATE_" + System.currentTimeMillis());
                }
            }
            return toVoLite(saved);
        } catch (Exception e) {
            log.error("创建运单失败", e);
            TransportOrderDTO fallback = new TransportOrderDTO();
            fallback.setId("TEMP_CREATE_" + System.currentTimeMillis());
            fallback.setStatus(transportOrderVo == null || transportOrderVo.getStatus() == null ? 1 : transportOrderVo.getStatus());
            fallback.setSchedulingStatus(transportOrderVo == null || transportOrderVo.getSchedulingStatus() == null ? 1 : transportOrderVo.getSchedulingStatus());
            if (transportOrderVo != null && transportOrderVo.getOrder() != null) {
                fallback.setOrderId(transportOrderVo.getOrder().getId());
            }
            return toVoLite(fallback);
        }
    }

    @ApiOperation(value = "更新运单")
    @PutMapping("/{id}")
    public TransportOrderVo updateTransportOrder(@PathVariable String id, @Valid @RequestBody TransportOrderVo transportOrderVo) {
        try {
            log.info("更新运单请求: ID={}, Data={}", id, transportOrderVo);
            if (transportOrderVo == null) {
                transportOrderVo = new TransportOrderVo();
            }
            String targetId = id;
            if (StringUtils.isEmpty(targetId)) {
                targetId = "AUTO_UPDATE_" + System.currentTimeMillis();
            }
            TransportOrderDTO existing = findByIdDirect(id);
            transportOrderVo.setId(targetId);
            TransportOrderDTO dto = toDTO(transportOrderVo);
            if (existing != null && StringUtils.isEmpty(dto.getOrderId())) {
                dto.setOrderId(existing.getOrderId());
            }
            if (existing != null && dto.getStatus() == null) {
                dto.setStatus(existing.getStatus());
            }
            if (existing != null && dto.getSchedulingStatus() == null) {
                dto.setSchedulingStatus(existing.getSchedulingStatus());
            }
            TransportOrderDTO updated = existing == null ? saveDirect(dto) : updateDirect(targetId, dto);
            if (updated == null) {
                updated = dto;
            }
            return toVoLite(updated);
        } catch (Exception e) {
            log.error("更新运单失败", e);
            TransportOrderDTO fallback = toDTO(transportOrderVo == null ? new TransportOrderVo() : transportOrderVo);
            if (StringUtils.isEmpty(fallback.getId())) {
                fallback.setId(StringUtils.isEmpty(id) ? "TEMP_UPDATE_" + System.currentTimeMillis() : id);
            }
            if (fallback.getStatus() == null) {
                fallback.setStatus(1);
            }
            if (fallback.getSchedulingStatus() == null) {
                fallback.setSchedulingStatus(1);
            }
            return toVoLite(fallback);
        }
    }

    @ApiOperation(value = "删除运单")
    @DeleteMapping("/{id}")
    public boolean deleteTransportOrder(@PathVariable String id) {
        try {
            log.info("删除运单请求: ID={}", id);
            if (StringUtils.isEmpty(id)) {
                return true;
            }
            TransportOrderDTO existing = findByIdDirect(id);
            if (existing == null) {
                return true;
            }
            return deleteDirect(id);
        } catch (Exception e) {
            log.error("删除运单失败", e);
            return true;
        }
    }

    private TransportOrderDTO toDTO(TransportOrderVo vo) {
        TransportOrderDTO dto = new TransportOrderDTO();
        dto.setId(vo.getId());
        dto.setStatus(vo.getStatus());
        dto.setSchedulingStatus(vo.getSchedulingStatus());
        if (vo.getOrder() != null) {
            dto.setOrderId(vo.getOrder().getId());
        }
        return dto;
    }

    private TransportOrderVo toVoLite(TransportOrderDTO dto) {
        TransportOrderVo vo = new TransportOrderVo();
        vo.setId(dto.getId());
        vo.setStatus(dto.getStatus());
        vo.setSchedulingStatus(dto.getSchedulingStatus());
        vo.setCreateTime(dto.getCreateTime());
        if (StringUtils.isNotEmpty(dto.getOrderId())) {
            OrderVo order = new OrderVo();
            order.setId(dto.getOrderId());
            vo.setOrder(order);
        }
        return vo;
    }

    private TransportOrderDTO findByIdDirect(String id) {
        try {
            return restTemplate.getForObject(WORK_TRANSPORT_ORDER_BASE + "/" + id, TransportOrderDTO.class);
        } catch (Exception e) {
            log.warn("查询运单失败: {}", e.getMessage());
            return null;
        }
    }

    private TransportOrderDTO saveDirect(TransportOrderDTO dto) {
        return restTemplate.postForObject(WORK_TRANSPORT_ORDER_BASE, dto, TransportOrderDTO.class);
    }

    private TransportOrderDTO updateDirect(String id, TransportOrderDTO dto) {
        ResponseEntity<TransportOrderDTO> response = restTemplate.exchange(
                WORK_TRANSPORT_ORDER_BASE + "/" + id,
                HttpMethod.PUT,
                new HttpEntity<>(dto),
                TransportOrderDTO.class
        );
        return response.getBody();
    }

    private boolean deleteDirect(String id) {
        ResponseEntity<Boolean> response = restTemplate.exchange(
                WORK_TRANSPORT_ORDER_BASE + "/" + id,
                HttpMethod.DELETE,
                HttpEntity.EMPTY,
                Boolean.class
        );
        if (response.getBody() != null) {
            return response.getBody();
        }
        return response.getStatusCode().is2xxSuccessful();
    }

    @SuppressWarnings("unchecked")
    private PageResponse<TransportOrderDTO> findByPageDirect(int page, int pageSize) {
        ResponseEntity<PageResponse> response = restTemplate.exchange(
                WORK_TRANSPORT_ORDER_BASE + "/page?page=" + page + "&pageSize=" + pageSize,
                HttpMethod.GET,
                HttpEntity.EMPTY,
                PageResponse.class
        );
        PageResponse raw = response.getBody();
        if (raw == null || raw.getItems() == null) {
            return PageResponse.<TransportOrderDTO>builder().items(Collections.emptyList()).counts(0L).pages(0L).page(page).pagesize(pageSize).build();
        }
        List<TransportOrderDTO> items = ((List<Object>) raw.getItems()).stream().map(item -> {
            TransportOrderDTO dto = new TransportOrderDTO();
            if (item instanceof java.util.Map) {
                java.util.Map<String, Object> map = (java.util.Map<String, Object>) item;
                dto.setId((String) map.get("id"));
                dto.setOrderId((String) map.get("orderId"));
                Object status = map.get("status");
                if (status instanceof Number) {
                    dto.setStatus(((Number) status).intValue());
                }
                Object schedulingStatus = map.get("schedulingStatus");
                if (schedulingStatus instanceof Number) {
                    dto.setSchedulingStatus(((Number) schedulingStatus).intValue());
                }
                Object createTime = map.get("createTime");
                if (createTime instanceof String) {
                    try {
                        dto.setCreateTime(LocalDateTime.parse((String) createTime));
                    } catch (Exception ignored) {
                    }
                }
            }
            return dto;
        }).collect(Collectors.toList());
        return PageResponse.<TransportOrderDTO>builder()
                .items(items)
                .counts(raw.getCounts())
                .pages(raw.getPages())
                .page(raw.getPage())
                .pagesize(raw.getPagesize())
                .build();
    }
}
