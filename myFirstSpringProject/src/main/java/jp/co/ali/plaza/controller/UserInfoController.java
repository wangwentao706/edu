package jp.co.ali.plaza.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.ali.plaza.entity.UserAuthEntity;
import jp.co.ali.plaza.entity.UserInfoEntity;
import jp.co.ali.plaza.form.RegisterForm;
import jp.co.ali.plaza.service.UserAuthService;
import jp.co.ali.plaza.service.UserInfoService;

@Controller
public class UserInfoController {

    private final UserInfoService userInfoService;
    private final UserAuthService userAuthService;

    public UserInfoController(
            UserInfoService userInfoService,
            UserAuthService userAuthService) {

        this.userInfoService = userInfoService;
        this.userAuthService = userAuthService;
    }

    // 用户列表页面
    @GetMapping("/users")
    public String list(Model model) {

        model.addAttribute(
                "userList",
                userInfoService.findAll());

        return "user-list";
    }

    // 打开新增用户页面
    @GetMapping("/users/new")
    public String newUser(Model model) {

        model.addAttribute(
                "registerForm",
                new RegisterForm());

        return "user-form";
    }

    // 新增用户
    @PostMapping("/users")
    public String insert(
            @Valid
            @ModelAttribute("registerForm")
            RegisterForm registerForm,
            BindingResult result) {

        // 输入验证失败
        if (result.hasErrors()) {
            return "user-form";
        }

        // 用户ID重复检查
        if (userAuthService.existsUserId(
                registerForm.getUserId())) {

            result.rejectValue(
                    "userId",
                    "duplicate",
                    "このユーザーIDはすでに登録されています");

            return "user-form";
        }

        String now = LocalDateTime.now()
                .format(
                        DateTimeFormatter.ofPattern(
                                "yyyyMMddHHmmss"));

        // mm_user_info 用对象
        UserInfoEntity userInfo =
                new UserInfoEntity();

        userInfo.setUserId(
                registerForm.getUserId());

        userInfo.setKanjiSei(
                registerForm.getKanjiSei());

        userInfo.setKanjiMei(
                registerForm.getKanjiMei());

        userInfo.setKanaSei(
                registerForm.getKanaSei());

        userInfo.setKanaMei(
                registerForm.getKanaMei());

        userInfo.setEmail(
                registerForm.getEmail());

        userInfo.setTelephoneNum(
                registerForm.getTelephoneNum());

        userInfo.setSex(
                registerForm.getSex());

        userInfo.setRemark(
                registerForm.getRemark());

        userInfo.setRecordCreater(
                registerForm.getUserId());

        userInfo.setRecordCreateDate(now);

        userInfo.setRecordUpdater(
                registerForm.getUserId());

        userInfo.setRecordUpdateDate(now);

        userInfo.setLastUpdateProgramId("US01");

        // mm_user_auth 用对象
        UserAuthEntity userAuth =
                new UserAuthEntity();

        userAuth.setUserId(
                registerForm.getUserId());

        userAuth.setPassword(
                registerForm.getPassword());

        userAuth.setNearestLoginDate(null);

        userAuth.setTodayLoginFailureCount(0);

        userAuth.setTotalLoginFailureCount(0);

        userAuth.setRecordCreater(
                registerForm.getUserId());

        userAuth.setRecordCreateDate(now);

        userAuth.setRecordUpdater(
                registerForm.getUserId());

        userAuth.setRecordUpdateDate(now);

        userAuth.setLastUpdateProgramId("US01");

        // 分别写入两张表
        userInfoService.insert(userInfo);
        userAuthService.insert(userAuth);

        return "redirect:/users";
    }

    // 打开修改页面
    @GetMapping("/users/edit/{userId}")
    public String edit(
            @PathVariable String userId,
            Model model) {

        UserInfoEntity user =
                userInfoService.findByUserId(userId);

        model.addAttribute(
                "userInfo",
                user);

        return "user-edit";
    }

    // 修改用户
    @PostMapping("/users/update")
    public String update(
            @Valid
            @ModelAttribute("userInfo")
            UserInfoEntity userInfo,
            BindingResult result) {

        // 输入验证失败
        if (result.hasErrors()) {
            return "user-edit";
        }

        String now = LocalDateTime.now()
                .format(
                        DateTimeFormatter.ofPattern(
                                "yyyyMMddHHmmss"));

        userInfo.setRecordUpdater(
                userInfo.getUserId());

        userInfo.setRecordUpdateDate(now);

        userInfo.setLastUpdateProgramId("US02");

        userInfoService.update(userInfo);

        return "redirect:/users";
    }

    // 删除用户
    @PostMapping("/users/delete/{userId}")
    public String delete(
            @PathVariable String userId) {

        userInfoService.deleteByUserId(userId);

        return "redirect:/users";
    }
}