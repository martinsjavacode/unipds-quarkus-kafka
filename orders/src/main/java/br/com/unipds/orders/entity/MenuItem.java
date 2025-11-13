package br.com.unipds.orders.entity;

import br.com.unipds.orders.enums.MenuCategory;
import io.quarkus.hibernate.reactive.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.math.BigDecimal;

@Entity(name = "menu_items")
public class MenuItem extends PanacheEntity {
	public String name;
	public String description;

	@Enumerated(EnumType.STRING)
	public MenuCategory category;
	public BigDecimal price;

	@Column(name = "promotional_price")
	public BigDecimal promotionalPrice;
}
