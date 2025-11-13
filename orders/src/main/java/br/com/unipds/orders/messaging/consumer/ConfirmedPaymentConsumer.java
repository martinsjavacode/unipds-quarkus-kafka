package br.com.unipds.orders.messaging.consumer;

import br.com.unipds.orders.entity.Order;
import br.com.unipds.orders.enums.OrderStatus;
import br.com.unipds.orders.messaging.events.ConfirmedPaymentEvents;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class ConfirmedPaymentConsumer {

	@Incoming("confirmedPayments")
	public Uni<Void> consume(ConfirmedPaymentEvents events) {
		return Panache.withTransaction(() ->
			Order.<Order>findById(events.orderId)
				.onItem()
				.ifNotNull()
				.invoke(order -> {
					order.status = OrderStatus.PAYED;
				})
		).replaceWithVoid();
	}
}
