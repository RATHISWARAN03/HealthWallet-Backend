package com.HealthWallet.model;

import java.sql.Timestamp;

public class Auditlogs {

    private int logId;
    private int userId;
    private int reportId;
    private String action;
    private Timestamp updateTime;

    public Auditlogs() {}

    public Auditlogs(int userId, int reportId, String action) {
        this.userId = userId;
        this.reportId = reportId;
        this.action = action;
    }

    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Timestamp getTime() {
        return updateTime;
    }

    public void setTime(Timestamp time) {
        this.updateTime = time;
    }

	@Override
	public String toString() {
		return "Auditlogs [logId=" + logId + ", userId=" + userId + ", reportId=" + reportId + ", action=" + action
				+ ", updateTime=" + updateTime + "]";
	}
    
}
