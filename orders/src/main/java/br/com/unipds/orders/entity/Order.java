package br.com.unipds.orders.entity;

import br.com.unipds.orders.enums.OrderStatus;
import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "orders")
@Table(name = "orders")
public class Order extends PanacheEntity {
	@Column(name = "created_at")
	public LocalDateTime createdAt;

	@Enumerated(EnumType.STRING)
	public OrderStatus status;

	@Embedded
	public Client client;

	@OneToMany(mappedBy = "order")
	public List<OrderItem> orderItems;

	@Override
	public String toString() {
		return "Order{" +
				"id=" + id +
				", orderItems=" + orderItems +
				", client=" + client +
				", status=" + status +
				", createdAt=" + createdAt +
				'}';
	}
}
