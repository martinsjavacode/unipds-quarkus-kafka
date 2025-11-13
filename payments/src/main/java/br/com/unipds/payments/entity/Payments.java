package br.com.unipds.payments.entity;


import br.com.unipds.payments.enums.PaymentStatus;
import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.math.BigDecimal;

@Entity(name = "payments")
public class Payments extends PanacheEntity {
	public BigDecimal amount;

	@Enumerated(EnumType.STRING)
	public PaymentStatus status;

	@Column(name = "order_id")
	public Long orderId;

	@Override
	public String toString() {
		return "Payments{" +
				"id=" + id +
				", orderId=" + orderId +
				", status=" + status +
				", amount=" + amount +
				'}';
	}
}
