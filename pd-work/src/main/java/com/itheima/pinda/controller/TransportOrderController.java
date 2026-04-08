package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.TransportOrderDTO;
import com.itheima.pinda.DTO.TransportOrderSearchDTO;
import com.itheima.pinda.common.utils.PageResponse;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transport-order")
public class TransportOrderController {

    @Autowired
    private org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;

    @PostMapping("")
    public TransportOrderDTO save(@RequestBody TransportOrderDTO dto) {
        if (dto == null) {
            dto = new TransportOrderDTO();
        }
        String id = StringUtils.isEmpty(dto.getId()) ? generateId() : dto.getId();
        Integer status = dto.getStatus() == null ? 1 : dto.getStatus();
        Integer schedulingStatus = dto.getSchedulingStatus() == null ? 1 : dto.getSchedulingStatus();
        String orderId = resolveOrderId(dto.getOrderId());
        try {
            jdbcTemplate.update(
                    "INSERT INTO pd_transport_order (id, order_id, status, scheduling_status, is_deleted) VALUES (?, ?, ?, ?, 0)",
                    id, orderId, status, schedulingStatus
            );
        } catch (Exception e) {
            id = generateId();
            jdbcTemplate.update(
                    "INSERT INTO pd_transport_order (id, order_id, status, scheduling_status, is_deleted) VALUES (?, ?, ?, ?, 0)",
                    id, orderId, status, schedulingStatus
            );
        }
        return findById(id);
    }

    @PutMapping("/{id}")
    public TransportOrderDTO updateById(@PathVariable(name = "id") String id, @RequestBody TransportOrderDTO dto) {
        TransportOrderDTO existing = findById(id);
        if (existing == null) {
            return null;
        }
        String orderId = StringUtils.isEmpty(dto.getOrderId()) ? existing.getOrderId() : dto.getOrderId();
        Integer status = dto.getStatus() == null ? existing.getStatus() : dto.getStatus();
        Integer schedulingStatus = dto.getSchedulingStatus() == null ? existing.getSchedulingStatus() : dto.getSchedulingStatus();
        jdbcTemplate.update(
                "UPDATE pd_transport_order SET order_id = ?, status = ?, scheduling_status = ?, update_time = NOW() WHERE id = ? AND is_deleted = 0",
                orderId, status, schedulingStatus, id
        );
        return findById(id);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteById(@PathVariable(name = "id") String id) {
        int updated = jdbcTemplate.update("UPDATE pd_transport_order SET is_deleted = 1, update_time = NOW() WHERE id = ? AND is_deleted = 0", id);
        return updated > 0;
    }

    @GetMapping("/page")
    public PageResponse<TransportOrderDTO> findByPage(@RequestParam(name = "page") Integer page,
                                                       @RequestParam(name = "pageSize") Integer pageSize,
                                                       @RequestParam(name = "orderId", required = false) String orderId,
                                                       @RequestParam(name = "status", required = false) Integer status,
                                                       @RequestParam(name = "schedulingStatus", required = false) Integer schedulingStatus) {
        int current = page == null || page < 1 ? 1 : page;
        int size = pageSize == null || pageSize < 1 ? 10 : pageSize;
        StringBuilder where = new StringBuilder(" FROM pd_transport_order WHERE is_deleted = 0 ");
        List<Object> params = new ArrayList<>();
        if (StringUtils.isNotEmpty(orderId)) {
            where.append(" AND order_id LIKE ? ");
            params.add("%" + orderId + "%");
        }
        if (status != null) {
            where.append(" AND status = ? ");
            params.add(status);
        }
        if (schedulingStatus != null) {
            where.append(" AND scheduling_status = ? ");
            params.add(schedulingStatus);
        }
        Long total = jdbcTemplate.queryForObject("SELECT COUNT(1)" + where, params.toArray(), Long.class);
        long counts = total == null ? 0L : total;
        List<Object> pageParams = new ArrayList<>(params);
        pageParams.add((current - 1) * size);
        pageParams.add(size);
        List<TransportOrderDTO> items = jdbcTemplate.query(
                "SELECT id, order_id, status, scheduling_status, is_deleted, create_time" + where + " ORDER BY create_time DESC LIMIT ?, ?",
                this::mapRow,
                pageParams.toArray()
        );
        long pages = counts == 0 ? 0 : (counts + size - 1) / size;
        return PageResponse.<TransportOrderDTO>builder()
                .items(items)
                .counts(counts)
                .page(current)
                .pagesize(size)
                .pages(pages)
                .build();
    }

    @GetMapping("/{id}")
    public TransportOrderDTO findById(@PathVariable(name = "id") String id) {
        List<TransportOrderDTO> list = jdbcTemplate.query(
                "SELECT id, order_id, status, scheduling_status, is_deleted, create_time FROM pd_transport_order WHERE id = ? AND is_deleted = 0 LIMIT 1",
                this::mapRow,
                id
        );
        return list.isEmpty() ? null : list.get(0);
    }

    @GetMapping("/orderId/{orderId}")
    public TransportOrderDTO findByOrderId(@PathVariable(name = "orderId") String orderId) {
        List<TransportOrderDTO> list = jdbcTemplate.query(
                "SELECT id, order_id, status, scheduling_status, is_deleted, create_time FROM pd_transport_order WHERE order_id = ? AND is_deleted = 0 ORDER BY create_time DESC LIMIT 1",
                this::mapRow,
                orderId
        );
        return list.isEmpty() ? null : list.get(0);
    }

    @GetMapping("orderIds")
    public List<TransportOrderDTO> findByOrderIds(@RequestParam(name = "ids", required = false) List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        String placeholders = String.join(",", Collections.nCopies(ids.size(), "?"));
        List<Object> params = new ArrayList<>(ids);
        return jdbcTemplate.query(
                "SELECT id, order_id, status, scheduling_status, is_deleted, create_time FROM pd_transport_order WHERE is_deleted = 0 AND order_id IN (" + placeholders + ")",
                this::mapRow,
                params.toArray()
        );
    }

    @PostMapping("list")
    public List<TransportOrderDTO> list(@RequestBody TransportOrderSearchDTO searchDTO) {
        StringBuilder sql = new StringBuilder("SELECT id, order_id, status, scheduling_status, is_deleted, create_time FROM pd_transport_order WHERE is_deleted = 0 ");
        List<Object> params = new ArrayList<>();
        if (searchDTO != null) {
            if (StringUtils.isNotEmpty(searchDTO.getId())) {
                sql.append(" AND id = ? ");
                params.add(searchDTO.getId());
            }
            if (StringUtils.isNotEmpty(searchDTO.getOrderId())) {
                sql.append(" AND order_id = ? ");
                params.add(searchDTO.getOrderId());
            }
            if (searchDTO.getStatus() != null) {
                sql.append(" AND status = ? ");
                params.add(searchDTO.getStatus());
            }
            if (searchDTO.getSchedulingStatus() != null) {
                sql.append(" AND scheduling_status = ? ");
                params.add(searchDTO.getSchedulingStatus());
            }
            if (searchDTO.getOrderIds() != null && !searchDTO.getOrderIds().isEmpty()) {
                String placeholders = String.join(",", Collections.nCopies(searchDTO.getOrderIds().size(), "?"));
                sql.append(" AND order_id IN (").append(placeholders).append(") ");
                params.addAll(searchDTO.getOrderIds());
            }
        }
        sql.append(" ORDER BY create_time DESC ");
        return jdbcTemplate.query(sql.toString(), this::mapRow, params.toArray());
    }

    private TransportOrderDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        TransportOrderDTO dto = new TransportOrderDTO();
        dto.setId(rs.getString("id"));
        dto.setOrderId(rs.getString("order_id"));
        dto.setStatus(rs.getInt("status"));
        dto.setSchedulingStatus(rs.getInt("scheduling_status"));
        java.sql.Timestamp createTime = rs.getTimestamp("create_time");
        dto.setCreateTime(createTime == null ? null : createTime.toLocalDateTime());
        return dto;
    }

    private String generateId() {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        return "TO" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + suffix;
    }

    private String resolveOrderId(String inputOrderId) {
        if (StringUtils.isNotEmpty(inputOrderId)) {
            return inputOrderId;
        }
        try {
            String latestOrderId = jdbcTemplate.queryForObject(
                    "SELECT id FROM pd_order ORDER BY create_time DESC LIMIT 1",
                    String.class
            );
            if (StringUtils.isNotEmpty(latestOrderId)) {
                return latestOrderId;
            }
        } catch (Exception ignored) {
        }
        return "AUTO_ORDER_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    }
}
