package com.misys.portal.cib.interfaces.components;

public class CoreBankingFTResponse {

	public String t24RefNo;

	public String recordStatus;

	public String rejectReason;

	public String fccReferenceId;

	public String getT24RefNo() {
		return t24RefNo;
	}

	public void setT24RefNo(String t24RefNo) {
		this.t24RefNo = t24RefNo;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRejectReason() {
		return rejectReason;
	}

	public void setRejectReason(String rejectReason) {
		this.rejectReason = rejectReason;
	}

	public String getFccReferenceId() {
		return fccReferenceId;
	}

	public void setFccReferenceId(String fccReferenceId) {
		this.fccReferenceId = fccReferenceId;
	}

	@Override
	public String toString() {
		StringBuffer buffer = new StringBuffer();
		buffer.append("TransactionStatusModel:").append("T24RefNo:").append(getT24RefNo()).append("RecordStatus:")
				.append(getRecordStatus()).append("RejectReason:").append(getRejectReason()).append("FccReferenceId:")
				.append(this.getFccReferenceId());

		return buffer.toString();
	}

}
