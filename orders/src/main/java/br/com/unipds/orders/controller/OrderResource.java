package br.com.unipds.orders.controller;

import br.com.unipds.orders.entity.Order;
import io.quarkus.panache.common.Parameters;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

import java.util.List;

@Path("orders")
public class OrderResource {

	@GET
	public Uni<List<Order>> list() {
		return Order.find("SELECT DISTINCT p FROM orders p LEFT JOIN FETCH p.orderItems").list();
	}

	@GET
	@Path("/{id}")
	public Uni<Order> getOrderById(@PathParam("id") Long id) {
		return Order.find(
				"FROM orders p LEFT JOIN FETCH p.orderItems WHERE p.id = :id",
						Parameters.with("id", id)
				).firstResult();
	}

}
