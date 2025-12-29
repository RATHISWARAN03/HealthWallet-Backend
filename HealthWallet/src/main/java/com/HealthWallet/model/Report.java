package com.HealthWallet.model;

import java.sql.Timestamp;

public class Report {

    private int reportId;
    private int userId;
    private String reportName;
    private String fileURL;
    private String fileType;
    private Timestamp uploaded;

    public Report() {
    	
    }

    public Report(int reportId, int userId, String reportName, String fileURL, String fileType, Timestamp uploaded) {
		super();
		this.reportId = reportId;
		this.userId = userId;
		this.reportName = reportName;
		this.fileURL = fileURL;
		this.fileType = fileType;
		this.uploaded = uploaded;
	}



	public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getFileURL() {
        return fileURL;
    }

    public void setFileURL(String fileURL) {
        this.fileURL = fileURL;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Timestamp getUploaded() {
        return uploaded;
    }

    public void setUploaded(Timestamp uploaded) {
        this.uploaded = uploaded;
    }

	@Override
	public String toString() {
		return "Report [reportId=" + reportId + ", userId=" + userId + ", reportName=" + reportName + ", fileURL="
				+ fileURL + ", fileType=" + fileType + ", uploaded=" + uploaded + "]";
	}
    
    
}
