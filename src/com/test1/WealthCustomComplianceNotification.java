package com.test1;

public class WealthCustomComplianceNotification {
	private long notificationId;
	private long ruleId;
	private String recipientId;
	private String recipientRole;
	private String notificationType;
	private String notificationChannel;
	private String notificationSubject;
	private String notificationMessage;
	private String triggerEvent;
	private String sentDate;
	private String acknowledgedDate;
	private String deliveryStatus;
	private String priority;

	public WealthCustomComplianceNotification() {

	}

	public WealthCustomComplianceNotification(long notificationId, long ruleId, String recipientId,
			String recipientRole, String notificationType, String notificationChannel, String notificationSubject,
			String notificationMessage, String triggerEvent, String sentDate, String acknowledgedDate,
			String deliveryStatus, String priority) {
		super();
		this.notificationId = notificationId;
		this.ruleId = ruleId;
		this.recipientId = recipientId;
		this.recipientRole = recipientRole;
		this.notificationType = notificationType;
		this.notificationChannel = notificationChannel;
		this.notificationSubject = notificationSubject;
		this.notificationMessage = notificationMessage;
		this.triggerEvent = triggerEvent;
		this.sentDate = sentDate;
		this.acknowledgedDate = acknowledgedDate;
		this.deliveryStatus = deliveryStatus;
		this.priority = priority;
	}

	public long getNotificationId() {
		return notificationId;
	}

	public void setNotificationId(long notificationId) {
		this.notificationId = notificationId;
	}

	public long getRuleId() {
		return ruleId;
	}

	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public String getRecipientId() {
		return recipientId;
	}

	public void setRecipientId(String recipientId) {
		this.recipientId = recipientId;
	}

	public String getRecipientRole() {
		return recipientRole;
	}

	public void setRecipientRole(String recipientRole) {
		this.recipientRole = recipientRole;
	}

	public String getNotificationType() {
		return notificationType;
	}

	public void setNotificationType(String notificationType) {
		this.notificationType = notificationType;
	}

	public String getNotificationChannel() {
		return notificationChannel;
	}

	public void setNotificationChannel(String notificationChannel) {
		this.notificationChannel = notificationChannel;
	}

	public String getNotificationSubject() {
		return notificationSubject;
	}

	public void setNotificationSubject(String notificationSubject) {
		this.notificationSubject = notificationSubject;
	}

	public String getNotificationMessage() {
		return notificationMessage;
	}

	public void setNotificationMessage(String notificationMessage) {
		this.notificationMessage = notificationMessage;
	}

	public String getTriggerEvent() {
		return triggerEvent;
	}

	public void setTriggerEvent(String triggerEvent) {
		this.triggerEvent = triggerEvent;
	}

	public String getSentDate() {
		return sentDate;
	}

	public void setSentDate(String sentDate) {
		this.sentDate = sentDate;
	}

	public String getAcknowledgedDate() {
		return acknowledgedDate;
	}

	public void setAcknowledgedDate(String acknowledgedDate) {
		this.acknowledgedDate = acknowledgedDate;
	}

	public String getDeliveryStatus() {
		return deliveryStatus;
	}

	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

}
