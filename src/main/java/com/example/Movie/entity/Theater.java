package com.example.Movie.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "theater")
public class Theater {

	@Id
	@Column(name = "id")
	private int id;

	@Column(name = "address")
	private String address;

	@Column(name = "name")
	private String name;

	@Column(name = "phone")
	private String phone;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

}
