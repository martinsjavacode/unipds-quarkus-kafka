package br.com.unipds.orders.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity(name = "order_items")
@Table(name = "order_items")
public class OrderItem extends PanacheEntity {
	public Long quantity;

	@Column(name = "unit_amount", precision = 12, scale = 2)
	public BigDecimal unitAmount;
	public String observation;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "order_id")
	public Order order;

	@ManyToOne
	@JoinColumn(name = "menu_item_id")
	public MenuItem menuItem;
}
