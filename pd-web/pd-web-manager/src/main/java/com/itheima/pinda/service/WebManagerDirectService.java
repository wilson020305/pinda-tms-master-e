package com.itheima.pinda.service;

import com.itheima.pinda.DTO.TransportOrderDTO;
import com.itheima.pinda.DTO.webManager.TransportOrderQueryDTO;
import com.itheima.pinda.common.utils.PageResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * WebManager直接HTTP调用服务
 * 绕过Feign和Ribbon，直接调用pd-aggregation服务
 */
@Slf4j
@Service
public class WebManagerDirectService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String PD_AGGREGATION_BASE_URL = "http://localhost:8191/tms-api";

    /**
     * 直接调用运单分页查询接口
     */
    public PageResponse<TransportOrderDTO> findTransportOrderByPageDirect(TransportOrderQueryDTO dto) {
        try {
            String url = PD_AGGREGATION_BASE_URL + "/webManager/transportOrder/page";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            HttpEntity<TransportOrderQueryDTO> request = new HttpEntity<>(dto, headers);
            
            log.info("直接调用pd-aggregation服务: {}", url);
            log.debug("请求参数: {}", dto);
            
            ResponseEntity<PageResponse<TransportOrderDTO>> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                new ParameterizedTypeReference<PageResponse<TransportOrderDTO>>() {}
            );
            
            log.info("pd-aggregation服务调用成功");
            return response.getBody();
            
        } catch (Exception e) {
            log.error("直接调用pd-aggregation服务失败", e);
            throw new RuntimeException("调用运单查询服务失败: " + e.getMessage(), e);
        }
    }
}
