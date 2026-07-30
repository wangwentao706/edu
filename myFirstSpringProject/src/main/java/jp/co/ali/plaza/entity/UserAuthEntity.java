package jp.co.ali.plaza.entity;

public class UserAuthEntity {

    private String userId;

    private String password;

    private String nearestLoginDate;

    private Integer todayLoginFailureCount;

    private Integer totalLoginFailureCount;

    private String recordCreater;

    private String recordCreateDate;

    private String recordUpdater;

    private String recordUpdateDate;

    private String lastUpdateProgramId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNearestLoginDate() {
        return nearestLoginDate;
    }

    public void setNearestLoginDate(String nearestLoginDate) {
        this.nearestLoginDate = nearestLoginDate;
    }

    public Integer getTodayLoginFailureCount() {
        return todayLoginFailureCount;
    }

    public void setTodayLoginFailureCount(
            Integer todayLoginFailureCount) {
        this.todayLoginFailureCount = todayLoginFailureCount;
    }

    public Integer getTotalLoginFailureCount() {
        return totalLoginFailureCount;
    }

    public void setTotalLoginFailureCount(
            Integer totalLoginFailureCount) {
        this.totalLoginFailureCount = totalLoginFailureCount;
    }

    public String getRecordCreater() {
        return recordCreater;
    }

    public void setRecordCreater(String recordCreater) {
        this.recordCreater = recordCreater;
    }

    public String getRecordCreateDate() {
        return recordCreateDate;
    }

    public void setRecordCreateDate(String recordCreateDate) {
        this.recordCreateDate = recordCreateDate;
    }

    public String getRecordUpdater() {
        return recordUpdater;
    }

    public void setRecordUpdater(String recordUpdater) {
        this.recordUpdater = recordUpdater;
    }

    public String getRecordUpdateDate() {
        return recordUpdateDate;
    }

    public void setRecordUpdateDate(String recordUpdateDate) {
        this.recordUpdateDate = recordUpdateDate;
    }

    public String getLastUpdateProgramId() {
        return lastUpdateProgramId;
    }

    public void setLastUpdateProgramId(
            String lastUpdateProgramId) {
        this.lastUpdateProgramId = lastUpdateProgramId;
    }
}