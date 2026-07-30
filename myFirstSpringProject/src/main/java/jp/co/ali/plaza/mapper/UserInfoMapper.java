package jp.co.ali.plaza.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.ali.plaza.entity.UserInfoEntity;

@Mapper
public interface UserInfoMapper {

    // 查询所有用户
    List<UserInfoEntity> findAll();

    // 根据用户ID查询
    UserInfoEntity findByUserId(
            @Param("userId") String userId);

    // 新增用户
    int insert(UserInfoEntity userInfo);

    // 修改用户
    int update(UserInfoEntity userInfo);

    // 删除用户
    int deleteByUserId(
            @Param("userId") String userId);
}