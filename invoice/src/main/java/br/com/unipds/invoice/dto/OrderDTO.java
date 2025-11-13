package br.com.unipds.invoice.dto;

import java.time.LocalDateTime;

public class OrderDTO {
	public Long id;
	public LocalDateTime createdAt;
	public String status;
	public ClientDTO client;
}
