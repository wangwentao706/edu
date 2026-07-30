package jp.co.ali.plaza.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.ali.plaza.entity.UserAuthEntity;
import jp.co.ali.plaza.entity.UserInfoEntity;

@Mapper
public interface UserAuthMapper {

    UserInfoEntity findByUserId(
            @Param("userId")
            String userId);

    int countByUserId(
            @Param("userId")
            String userId);

    int insert(
            UserAuthEntity userAuthEntity);

    int updateLoginSuccess(
            @Param("userId")
            String userId,
            @Param("now")
            String now);

    int clearTodayLoginFailureCount(
            @Param("userId")
            String userId,
            @Param("now")
            String now);

    int countUpLoginFailureCount(
            @Param("userId")
            String userId,
            @Param("now")
            String now);
}