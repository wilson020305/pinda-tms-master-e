package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.dto.PartnerCreateDTO;
import com.itheima.pinda.dto.PartnerQueryDTO;
import com.itheima.pinda.dto.PartnerUpdateDTO;
import com.itheima.pinda.entity.Partner;
import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.enums.PartnerType;
import com.itheima.pinda.mapper.PartnerMapper;
import com.itheima.pinda.service.PartnerService;
import com.itheima.pinda.vo.PartnerDetailVO;
import com.itheima.pinda.vo.PartnerStatisticsVO;
import com.itheima.pinda.vo.PartnerVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 合作伙伴服务实现
 */
@Slf4j
@Service
public class PartnerServiceImpl extends ServiceImpl<PartnerMapper, Partner> implements PartnerService {

    @Autowired
    private PartnerMapper partnerMapper;

    @Override
    public IPage<PartnerVO> getPartnerPage(PartnerQueryDTO queryDTO) {
        Page<PartnerVO> page = new Page<>();
        page.setCurrent(queryDTO.getCurrent());
        page.setSize(queryDTO.getSize());
        IPage<PartnerVO> result = partnerMapper.selectPartnerPage(page, queryDTO);
        if (result != null && result.getRecords() != null) {
            for (PartnerVO vo : result.getRecords()) {
                if (vo != null) {
                    vo.setPartnerTypeText();
                    vo.setStatusText();
                    vo.setCreditLevelText();
                }
            }
        }
        return result;
    }

    @Override
    public PartnerDetailVO getPartnerDetail(Long partnerId) {
        Partner p = getById(partnerId);
        if (p == null || (p.getIsDeleted() != null && p.getIsDeleted() == 1)) {
            return null;
        }
        PartnerDetailVO vo = new PartnerDetailVO();
        vo.setId(p.getId());
        vo.setPartnerCode(p.getPartnerCode());
        vo.setPartnerName(p.getPartnerName());
        vo.setPartnerType(p.getPartnerType());
        vo.setBusinessLicense(p.getBusinessLicense());
        vo.setContactPerson(p.getContactPerson());
        vo.setContactPhone(p.getContactPhone());
        vo.setContactEmail(p.getContactEmail());
        vo.setProvince(p.getProvince());
        vo.setCity(p.getCity());
        vo.setDistrict(p.getDistrict());
        vo.setAddressDetail(p.getAddressDetail());
        vo.setBusinessScope(p.getBusinessScope());
        vo.setDescription(p.getDescription());
        vo.setStatus(p.getStatus());
        vo.setCreditLevel(p.getCreditLevel());
        vo.setCreateTime(p.getCreateTime());
        vo.setUpdateTime(p.getUpdateTime());
        vo.setPartnerTypeText();
        vo.setStatusText();
        vo.setCreditLevelText();
        vo.setFullAddress();
        return vo;
    }

    @Override
    public Long createPartner(PartnerCreateDTO createDTO) {
        Partner entity = new Partner();
        PartnerType storageType = normalizeTypeForStorage(createDTO.getPartnerType());
        entity.setPartnerName(createDTO.getPartnerName());
        entity.setPartnerType(storageType);
        entity.setBusinessLicense(createDTO.getBusinessLicense());
        entity.setContactPerson(createDTO.getContactPerson());
        entity.setContactPhone(createDTO.getContactPhone());
        entity.setContactEmail(createDTO.getContactEmail());
        entity.setProvince(createDTO.getProvince());
        entity.setCity(createDTO.getCity());
        entity.setDistrict(createDTO.getDistrict());
        entity.setAddressDetail(createDTO.getAddressDetail());
        entity.setBusinessScope(createDTO.getBusinessScope());
        entity.setDescription(createDTO.getDescription());
        entity.setStatus(PartnerStatus.PENDING);
        entity.setIsDeleted(0);
        String code = generatePartnerCode(storageType.name());
        entity.setPartnerCode(code);
        this.save(entity);
        return entity.getId();
    }

    @Override
    public Boolean updatePartner(Long partnerId, PartnerUpdateDTO updateDTO) {
        Partner p = getById(partnerId);
        if (p == null || (p.getIsDeleted() != null && p.getIsDeleted() == 1)) {
            return false;
        }
        if (StringUtils.hasText(updateDTO.getPartnerName())) p.setPartnerName(updateDTO.getPartnerName());
        if (StringUtils.hasText(updateDTO.getBusinessLicense())) p.setBusinessLicense(updateDTO.getBusinessLicense());
        if (StringUtils.hasText(updateDTO.getContactPerson())) p.setContactPerson(updateDTO.getContactPerson());
        if (StringUtils.hasText(updateDTO.getContactPhone())) p.setContactPhone(updateDTO.getContactPhone());
        if (StringUtils.hasText(updateDTO.getContactEmail())) p.setContactEmail(updateDTO.getContactEmail());
        if (StringUtils.hasText(updateDTO.getProvince())) p.setProvince(updateDTO.getProvince());
        if (StringUtils.hasText(updateDTO.getCity())) p.setCity(updateDTO.getCity());
        if (StringUtils.hasText(updateDTO.getDistrict())) p.setDistrict(updateDTO.getDistrict());
        if (StringUtils.hasText(updateDTO.getAddressDetail())) p.setAddressDetail(updateDTO.getAddressDetail());
        if (StringUtils.hasText(updateDTO.getBusinessScope())) p.setBusinessScope(updateDTO.getBusinessScope());
        if (StringUtils.hasText(updateDTO.getDescription())) p.setDescription(updateDTO.getDescription());
        return this.updateById(p);
    }

    @Override
    public Boolean deletePartner(Long partnerId) {
        Partner p = getById(partnerId);
        if (p == null) {
            return false;
        }
        p.setIsDeleted(1);
        return this.updateById(p);
    }

    @Override
    public Boolean updatePartnerStatus(Long partnerId, PartnerStatus status, String reason) {
        Partner p = getById(partnerId);
        if (p == null || (p.getIsDeleted() != null && p.getIsDeleted() == 1)) {
            return false;
        }
        p.setStatus(status);
        return this.updateById(p);
    }

    @Override
    public Boolean batchUpdatePartnerStatus(List<Long> partnerIds, PartnerStatus status, String reason) {
        if (partnerIds == null || partnerIds.isEmpty()) {
            return false;
        }
        // 简化处理：逐个更新，避免引入额外SQL
        boolean ok = true;
        for (Long id : partnerIds) {
            ok &= updatePartnerStatus(id, status, reason);
        }
        return ok;
    }

    @Override
    public String generatePartnerCode(String partnerType) {
        if (!StringUtils.hasText(partnerType)) {
            partnerType = PartnerType.CUSTOMER.name();
        }
        String prefix;
        try {
            PartnerType type = PartnerType.valueOf(partnerType);
            // CARRIER->CAR, CUSTOMER->CUS, SUPPLIER->SUP
            switch (type) {
                case OPERATOR:
                case DRIVER:
                case CARRIER:
                    prefix = "CAR";
                    break;
                case SUPPLIER:
                    prefix = "SUP";
                    break;
                case CUSTOMER:
                default:
                    prefix = "CUS";
            }
        } catch (Exception e) {
            prefix = "CUS";
        }
        int prefixLength = prefix.length();
        Integer next = partnerMapper.getNextCodeNumber(prefix, prefixLength);
        if (next == null) next = 1;
        return String.format("%s%05d", prefix, next);
    }

    @Override
    public Boolean checkPartnerNameExists(String partnerName, Long excludeId) {
        Integer cnt = partnerMapper.checkPartnerNameExists(partnerName, excludeId);
        return cnt != null && cnt > 0;
    }

    @Override
    public Boolean checkContactPhoneExists(String contactPhone, Long excludeId) {
        Integer cnt = partnerMapper.checkContactPhoneExists(contactPhone, excludeId);
        return cnt != null && cnt > 0;
    }

    @Override
    public PartnerStatisticsVO getPartnerStatistics() {
        Map<String, Object> map = partnerMapper.getPartnerStatistics();
        PartnerStatisticsVO vo = new PartnerStatisticsVO();
        if (map != null) {
            vo.setTotalCount(getInt(map.get("totalCount")));
            vo.setActiveCount(getInt(map.get("activeCount")));
            vo.setSuspendedCount(getInt(map.get("suspendedCount")));
            vo.setBlacklistCount(getInt(map.get("blacklistCount")));
            vo.setCustomerCount(getInt(map.get("customerCount")));
            vo.setCarrierCount(getInt(map.get("carrierCount")));
            vo.setSupplierCount(getInt(map.get("supplierCount")));
        }
        return vo;
    }

    @Override
    public List<PartnerVO> getPartnersByType(String partnerType, String status) {
        LambdaQueryWrapper<Partner> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(partnerType)) {
            try {
                qw.eq(Partner::getPartnerType, PartnerType.valueOf(partnerType));
            } catch (Exception ignored) {}
        }
        if (StringUtils.hasText(status)) {
            try {
                qw.eq(Partner::getStatus, PartnerStatus.valueOf(status));
            } catch (Exception ignored) {}
        }
        qw.eq(Partner::getIsDeleted, 0).orderByDesc(Partner::getCreateTime);
        List<Partner> list = this.list(qw);
        List<PartnerVO> res = new ArrayList<>();
        for (Partner p : list) {
            PartnerVO vo = new PartnerVO();
            vo.setId(p.getId());
            vo.setPartnerCode(p.getPartnerCode());
            vo.setPartnerName(p.getPartnerName());
            vo.setPartnerType(p.getPartnerType());
            vo.setContactPerson(p.getContactPerson());
            vo.setContactPhone(p.getContactPhone());
            vo.setContactEmail(p.getContactEmail());
            vo.setStatus(p.getStatus());
            vo.setCreditLevel(p.getCreditLevel());
            vo.setCreateTime(p.getCreateTime());
            vo.setLastActiveTime(p.getUpdateTime());
            vo.setPartnerTypeText();
            vo.setStatusText();
            vo.setCreditLevelText();
            res.add(vo);
        }
        return res;
    }

    @Override
    public List<PartnerVO> searchPartners(String keyword, Integer limit) {
        LambdaQueryWrapper<Partner> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            qw.and(q -> q.like(Partner::getPartnerName, keyword)
                         .or().like(Partner::getContactPerson, keyword)
                         .or().like(Partner::getContactPhone, keyword));
        }
        qw.eq(Partner::getIsDeleted, 0).orderByDesc(Partner::getCreateTime);
        if (limit == null || limit <= 0) limit = 10;
        Page<Partner> page = new Page<>(1, limit);
        IPage<Partner> p = this.page(page, qw);
        List<PartnerVO> res = new ArrayList<>();
        for (Partner item : p.getRecords()) {
            PartnerVO vo = new PartnerVO();
            vo.setId(item.getId());
            vo.setPartnerCode(item.getPartnerCode());
            vo.setPartnerName(item.getPartnerName());
            vo.setPartnerType(item.getPartnerType());
            vo.setContactPerson(item.getContactPerson());
            vo.setContactPhone(item.getContactPhone());
            vo.setContactEmail(item.getContactEmail());
            vo.setStatus(item.getStatus());
            vo.setCreditLevel(item.getCreditLevel());
            vo.setCreateTime(item.getCreateTime());
            vo.setLastActiveTime(item.getUpdateTime());
            vo.setPartnerTypeText();
            vo.setStatusText();
            vo.setCreditLevelText();
            res.add(vo);
        }
        return res;
    }

    private int getInt(Object o) {
        if (o == null) return 0;
        if (o instanceof Number) return ((Number) o).intValue();
        try { return Integer.parseInt(o.toString()); } catch (Exception e) { return 0; }
    }

    private PartnerType normalizeTypeForStorage(PartnerType type) {
        if (type == null) {
            return PartnerType.CUSTOMER;
        }
        if (type == PartnerType.OPERATOR || type == PartnerType.DRIVER) {
            return PartnerType.CARRIER;
        }
        return type;
    }
}
