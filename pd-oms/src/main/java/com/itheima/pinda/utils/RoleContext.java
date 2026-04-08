package com.itheima.pinda.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleContext {
    private String roleCode;
    private String userId;
    private String orgId;
}
