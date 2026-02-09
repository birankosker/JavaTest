package com.neotech.lesson26;

public class DoctorTest {

	public static void main(String[] args) {

		Doctor d1 = new Doctor();
		d1.setEmail("d1@outlook.com");
		d1.setLicenseId(231);
		d1.setPhone("(555) 234 4314");
		
		System.out.println(d1.getEmail());
		System.out.println(d1.getLicenseId());
		System.out.println(d1.getPhone());
	}

}
