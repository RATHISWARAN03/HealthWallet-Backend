package com.HealthWallet.model;

import java.sql.Timestamp;

public class Vital {
	private int vitalId;
	private int userId;
	private String vitalType;
	private String vitalValue;
	private Timestamp recordedDate;
	
	public Vital() {
		// TODO Auto-generated constructor stub
	}

	public Vital(int vitalId, int userId, String vitalType, String vitalValue, Timestamp recordedDate) {
		super();
		this.vitalId = vitalId;
		this.userId = userId;
		this.vitalType = vitalType;
		this.vitalValue = vitalValue;
		this.recordedDate = recordedDate;
	}
	
	public int getVitalId() {
		return vitalId;
	}

	public void setVitalId(int vitalId) {
		this.vitalId = vitalId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getVitalType() {
		return vitalType;
	}

	public void setVitalType(String vitalType) {
		this.vitalType = vitalType;
	}

	public String getVitalValue() {
		return vitalValue;
	}

	public void setVitalValue(String vitalValue) {
		this.vitalValue = vitalValue;
	}

	public Timestamp getRecordedDate() {
		return recordedDate;
	}

	public void setRecordedDate(Timestamp recordedDate) {
		this.recordedDate = recordedDate;
	}

	@Override
	public String toString() {
		return "Vital [vitalId=" + vitalId + ", userId=" + userId + ", vitalType=" + vitalType + ", vitalValue="
				+ vitalValue + ", recordedDate=" + recordedDate + "]";
	}
}
