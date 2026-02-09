package com.neotech.lesson26;

public class Doctor {

	private long licenseId;
	private String phone, email;
	
	//getter for licenseId
	public long getLicenseId() {
		return this.licenseId;
	}
	
	public String getPhone() {
		return this.phone;
	}
	
	//getter for email
	public String getEmail() {
		return this.email;
	}
	
	//setter for licenseId
	public void setLicenseId(long licenseId) {
		this.licenseId = licenseId;
	}
	
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	public void setEmail(String email) {
		if(!email.isEmpty()) {
			if(email.contains("@gmail.com")) {
				this.email = email;
			}else {
				System.out.println("only gmail accounts are accepted");
			}
		}else {
			System.out.println("email can not be empty");
		}
	}
}
