package com.aadhar;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;


@Entity
public class person {
	@Id
	private long id;
	private String name;
	@OneToOne
	private aadhar adhar;
	
	public aadhar getAdhar() {
		return adhar;
	}
	public void setAdhar(aadhar adhar) {
		this.adhar = adhar;
	}
	
	public long getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setId(long id) {
		this.id = id;
	}
}
