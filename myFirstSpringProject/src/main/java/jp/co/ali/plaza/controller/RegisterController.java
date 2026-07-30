package jp.co.ali.plaza.controller;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import jp.co.ali.plaza.entity.UserAuthEntity;
import jp.co.ali.plaza.entity.UserInfoEntity;
import jp.co.ali.plaza.form.RegisterForm;
import jp.co.ali.plaza.service.UserAuthService;
import jp.co.ali.plaza.service.UserInfoService;

@Controller
@SessionAttributes("registerForm")
public class RegisterController {

    private final UserAuthService userAuthService;
    private final UserInfoService userInfoService;

    public RegisterController(
            UserAuthService userAuthService,
            UserInfoService userInfoService) {

        this.userAuthService = userAuthService;
        this.userInfoService = userInfoService;
    }

    @ModelAttribute("registerForm")
    public RegisterForm createRegisterForm() {
        return new RegisterForm();
    }

    @GetMapping("/input")
    public String input() {
        return "input";
    }

    @PostMapping("/confirm")
    public String confirm(
            @Valid @ModelAttribute("registerForm")
            RegisterForm registerForm,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "input";
        }

        if (userAuthService.existsUserId(registerForm.getUserId())) {

            bindingResult.rejectValue(
                    "userId",
                    "duplicate",
                    "このユーザーIDはすでに登録されています"
            );

            return "input";
        }

        return "confirm";
    }

    @PostMapping("/back")
    public String back() {
        return "input";
    }

    @PostMapping("/complete")
    public String complete(
            @ModelAttribute("registerForm")
            RegisterForm registerForm,
            SessionStatus sessionStatus) {

        UserAuthEntity userAuth = new UserAuthEntity();

        userAuth.setUserId(registerForm.getUserId());
        userAuth.setPassword(registerForm.getPassword());
        userAuth.setTodayLoginFailureCount(0);
        userAuth.setTotalLoginFailureCount(0);

        userAuthService.insert(userAuth);

        UserInfoEntity userInfo = new UserInfoEntity();

        userInfo.setUserId(registerForm.getUserId());
        userInfo.setKanjiSei(registerForm.getKanjiSei());
        userInfo.setKanjiMei(registerForm.getKanjiMei());
        userInfo.setKanaSei(registerForm.getKanaSei());
        userInfo.setKanaMei(registerForm.getKanaMei());
        userInfo.setEmail(registerForm.getEmail());
        userInfo.setTelephoneNum(registerForm.getTelephoneNum());
        userInfo.setSex(registerForm.getSex());
        userInfo.setRemark(registerForm.getRemark());

        userInfoService.insert(userInfo);

        sessionStatus.setComplete();

        return "complete";
    }
}