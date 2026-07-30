package jp.co.ali.plaza.service;

import org.springframework.stereotype.Service;

import jp.co.ali.plaza.entity.UserAuthEntity;
import jp.co.ali.plaza.mapper.UserAuthMapper;

@Service
public class UserAuthService {

    private final UserAuthMapper userAuthMapper;

    public UserAuthService(
            UserAuthMapper userAuthMapper) {

        this.userAuthMapper = userAuthMapper;
    }

    public boolean existsUserId(
            String userId) {

        return userAuthMapper
                .countByUserId(userId) > 0;
    }

    public void insert(
            UserAuthEntity userAuth) {

        userAuthMapper.insert(userAuth);
    }
}