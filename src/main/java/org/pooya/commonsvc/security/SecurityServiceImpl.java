package org.pooya.commonsvc.security;

import org.incn.common.configs.model.ClientPrinciple;
import org.incn.common.security.service.api.SecurityService;
import org.incn.common.util.token.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

@Service
public class SecurityServiceImpl implements SecurityService {
    private static final Logger log = LoggerFactory.getLogger(SecurityServiceImpl.class);
    private final JwtUtil jwtUtils;
    private final RedisTemplate redisTemplate;
    @Value("${check.token.is.test}")
    public boolean checkTokenIsTest;

    public boolean checkToken(String token) {
        if (!this.checkTokenIsTest) {
            try {
                return this.jwtUtils.validateToken(token);
            } catch (Exception e) {
                log.error("exception on checking jwt token at time:{}, exception is {}", System.currentTimeMillis(), e);
                return false;
            }
        } else {
            return true;
        }
    }

    public boolean hasActiveSession(String username) {
        ValueOperations<String, ClientPrinciple> valueOperations = this.redisTemplate.opsForValue();
        String key = username;

        Boolean hasKey;
        try {
            hasKey = valueOperations.getOperations().hasKey(key);
        } catch (Exception e) {
            log.error("Exception on connecting to Redis server for getting Client principle at checking user's active session process at time:{} , exception is:{}", System.currentTimeMillis(), e);
            return false;
        }

        return Boolean.TRUE.equals(hasKey);
    }

    public SecurityServiceImpl(final JwtUtil jwtUtils, final RedisTemplate redisTemplate) {
        this.jwtUtils = jwtUtils;
        this.redisTemplate = redisTemplate;
    }
}

