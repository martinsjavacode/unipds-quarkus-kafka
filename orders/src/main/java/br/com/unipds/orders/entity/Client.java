package br.com.unipds.orders.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Client {
	@Column(name = "client_name")
	public String name;

	@Column(name = "client_document")
	public String document;

	@Column(name = "client_phone")
	public String phone;

	@Column(name = "client_address")
	public String address;
}
