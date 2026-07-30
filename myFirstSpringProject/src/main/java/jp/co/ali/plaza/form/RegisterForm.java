package jp.co.ali.plaza.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterForm {

    @NotBlank(
            message = "ユーザーIDを入力してください")
    @Size(
            max = 8,
            message = "ユーザーIDは8文字以内で入力してください")
    private String userId;

    @NotBlank(
            message = "パスワードを入力してください")
    @Size(
            min = 8,
            max = 20,
            message = "パスワードは8文字以上20文字以内で入力してください")
    private String password;

    @NotBlank(
            message = "漢字姓を入力してください")
    private String kanjiSei;

    @NotBlank(
            message = "漢字名を入力してください")
    private String kanjiMei;

    @NotBlank(
            message = "かな姓を入力してください")
    private String kanaSei;

    @NotBlank(
            message = "かな名を入力してください")
    private String kanaMei;

    @NotBlank(
            message = "メールアドレスを入力してください")
    @Email(
            message = "正しいメールアドレスを入力してください")
    private String email;

    @NotBlank(message = "電話番号を入力してください")
    @Pattern(
        regexp = "^[0-9]{11}$",
        message = "電話番号はハイフンなしの11桁で入力してください"
    )
    private String telephoneNum;

    @NotBlank(
            message = "性別を選択してください")
    private String sex;

    private String remark;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(
            String password) {
        this.password = password;
    }

    public String getKanjiSei() {
        return kanjiSei;
    }

    public void setKanjiSei(
            String kanjiSei) {
        this.kanjiSei = kanjiSei;
    }

    public String getKanjiMei() {
        return kanjiMei;
    }

    public void setKanjiMei(
            String kanjiMei) {
        this.kanjiMei = kanjiMei;
    }

    public String getKanaSei() {
        return kanaSei;
    }

    public void setKanaSei(
            String kanaSei) {
        this.kanaSei = kanaSei;
    }

    public String getKanaMei() {
        return kanaMei;
    }

    public void setKanaMei(
            String kanaMei) {
        this.kanaMei = kanaMei;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email) {
        this.email = email;
    }

    public String getTelephoneNum() {
        return telephoneNum;
    }

    public void setTelephoneNum(
            String telephoneNum) {
        this.telephoneNum = telephoneNum;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(
            String sex) {
        this.sex = sex;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(
            String remark) {
        this.remark = remark;
    }
}