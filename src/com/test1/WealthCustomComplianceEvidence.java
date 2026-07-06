package com.test1;

public class WealthCustomComplianceEvidence {
	private long evidenceId;
	private long ruleId;
	private long assessmentId;
	private String evidenceName;
	private String evidenceType;
	private String documentReference;
	private String storageLocation;
	private String submittedBy;
	private String submittedDate;
	private String verifiedBy;
	private String verifiedDate;
	private String verificationStatus;
	private String expiryDate;

	public WealthCustomComplianceEvidence() {

	}

	public WealthCustomComplianceEvidence(long evidenceId, long ruleId, long assessmentId, String evidenceName,
			String evidenceType, String documentReference, String storageLocation, String submittedBy,
			String submittedDate, String verifiedBy, String verifiedDate, String verificationStatus,
			String expiryDate) {
		super();
		this.evidenceId = evidenceId;
		this.ruleId = ruleId;
		this.assessmentId = assessmentId;
		this.evidenceName = evidenceName;
		this.evidenceType = evidenceType;
		this.documentReference = documentReference;
		this.storageLocation = storageLocation;
		this.submittedBy = submittedBy;
		this.submittedDate = submittedDate;
		this.verifiedBy = verifiedBy;
		this.verifiedDate = verifiedDate;
		this.verificationStatus = verificationStatus;
		this.expiryDate = expiryDate;
	}

	public long getEvidenceId() {
		return evidenceId;
	}

	public void setEvidenceId(long evidenceId) {
		this.evidenceId = evidenceId;
	}

	public long getRuleId() {
		return ruleId;
	}

	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public long getAssessmentId() {
		return assessmentId;
	}

	public void setAssessmentId(long assessmentId) {
		this.assessmentId = assessmentId;
	}

	public String getEvidenceName() {
		return evidenceName;
	}

	public void setEvidenceName(String evidenceName) {
		this.evidenceName = evidenceName;
	}

	public String getEvidenceType() {
		return evidenceType;
	}

	public void setEvidenceType(String evidenceType) {
		this.evidenceType = evidenceType;
	}

	public String getDocumentReference() {
		return documentReference;
	}

	public void setDocumentReference(String documentReference) {
		this.documentReference = documentReference;
	}

	public String getStorageLocation() {
		return storageLocation;
	}

	public void setStorageLocation(String storageLocation) {
		this.storageLocation = storageLocation;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getVerifiedDate() {
		return verifiedDate;
	}

	public void setVerifiedDate(String verifiedDate) {
		this.verifiedDate = verifiedDate;
	}

	public String getVerificationStatus() {
		return verificationStatus;
	}

	public void setVerificationStatus(String verificationStatus) {
		this.verificationStatus = verificationStatus;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

}
