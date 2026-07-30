package jp.co.ali.plaza.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.ali.plaza.entity.UserInfoEntity;
import jp.co.ali.plaza.mapper.UserInfoMapper;

@Service
public class UserInfoService {

    private final UserInfoMapper userInfoMapper;

    public UserInfoService(UserInfoMapper userInfoMapper) {
        this.userInfoMapper = userInfoMapper;
    }

    // 查询所有用户
    public List<UserInfoEntity> findAll() {
        return userInfoMapper.findAll();
    }

    // 根据用户ID查询
    public UserInfoEntity findByUserId(String userId) {
        return userInfoMapper.findByUserId(userId);
    }

    // 新增用户
    @Transactional
    public void insert(UserInfoEntity userInfo) {
        userInfoMapper.insert(userInfo);
    }

    // 修改用户
    @Transactional
    public void update(UserInfoEntity userInfo) {
        userInfoMapper.update(userInfo);
    }

    // 删除用户
    @Transactional
    public void deleteByUserId(String userId) {
        userInfoMapper.deleteByUserId(userId);
    }
}