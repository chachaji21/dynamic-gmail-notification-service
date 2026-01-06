package com.gmail.notification.service.DTO;

public class MailRequestDto {

    public MailRequestDto(String tomail, String subject, String body) {
		super();
		this.tomail = tomail;
		this.subject = subject;
		this.body = body;
	}
	private String tomail;
    public String getTomail() {
		return tomail;
	}
	public void setTomail(String tomail) {
		this.tomail = tomail;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	private String subject;
    private String body;

    
}