package com.itheima.pinda.auth.server.utils;

import com.itheima.pinda.auth.server.properties.AuthServerProperties;
import com.itheima.pinda.auth.utils.JwtHelper;
import com.itheima.pinda.auth.utils.JwtUserInfo;
import com.itheima.pinda.auth.utils.Token;
import com.itheima.pinda.exception.BizException;
import com.itheima.pinda.exception.code.ExceptionCode;
import lombok.AllArgsConstructor;

/**
 * jwt token 工具
 *
 */
@AllArgsConstructor
public class JwtTokenServerUtils {
    /**
     * 认证服务端使用，如 authority-server
     * 生成和 解析token
     */
    private AuthServerProperties authServerProperties;

    /**
     * 生成token
     *
     * @param jwtInfo
     * @param expire
     * @return
     * @throws BizException
     */
    public Token generateUserToken(JwtUserInfo jwtInfo, Integer expire) throws BizException {
        AuthServerProperties.TokenInfo userTokenInfo = getUserTokenInfo();
        if (userTokenInfo.getPriKey() == null || userTokenInfo.getPriKey().trim().isEmpty()) {
            throw new BizException(ExceptionCode.ILLEGALA_ARGUMENT_EX.getCode(), "认证配置缺失: authentication.user.priKey");
        }
        if (expire == null || expire <= 0) {
            expire = userTokenInfo.getExpire();
        }
        return JwtHelper.generateUserToken(jwtInfo, userTokenInfo.getPriKey(), expire);
    }

    /**
     * 解析token
     *
     * @param token
     * @return
     * @throws BizException
     */
    public JwtUserInfo getUserInfo(String token) throws BizException {
        AuthServerProperties.TokenInfo userTokenInfo = getUserTokenInfo();
        if (userTokenInfo.getPubKey() == null || userTokenInfo.getPubKey().trim().isEmpty()) {
            throw new BizException(ExceptionCode.ILLEGALA_ARGUMENT_EX.getCode(), "认证配置缺失: authentication.user.pubKey");
        }
        return JwtHelper.getJwtFromToken(token, userTokenInfo.getPubKey());
    }

    private AuthServerProperties.TokenInfo getUserTokenInfo() {
        if (authServerProperties == null || authServerProperties.getUser() == null) {
            throw new BizException(ExceptionCode.ILLEGALA_ARGUMENT_EX.getCode(), "认证配置缺失: authentication.user");
        }
        return authServerProperties.getUser();
    }


}
