package br.com.unipds.payments.controller;

import br.com.unipds.payments.entity.Payments;
import br.com.unipds.payments.events.ConfirmedPaymentEvent;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

import java.util.List;

import static br.com.unipds.payments.enums.PaymentStatus.CONFIRMED;

@Path("/payments")
public class PaymentsResource {

	@Inject
	@Channel("confirmedPayments")
	Emitter<ConfirmedPaymentEvent> emitter;

	@GET
	public Uni<List<Payments>> getPayments() {
		return Payments.listAll();
	}

	@GET
	@Path("/{id}")
	public Uni<Payments> getPaymentById(@PathParam("id") Long id) {
		return Payments.findById(id);
	}

	@PUT
	@Path("/{id}")
	public Uni<Payments> confirmPayment(@PathParam("id") Long id) {
		return Panache.withTransaction(() ->
			Payments.<Payments>findById(id)
				.onItem()
				.ifNotNull()
				.invoke(payment -> {
					payment.status = CONFIRMED;

					// kafka emit
					final var paymentEvent = new ConfirmedPaymentEvent(
						payment.id,
						payment.orderId,
						payment.amount
					);
					emitter.send(paymentEvent);
				})
		);
	}
}
