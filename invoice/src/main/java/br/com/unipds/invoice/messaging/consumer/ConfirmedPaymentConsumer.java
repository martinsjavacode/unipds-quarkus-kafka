package br.com.unipds.invoice.messaging.consumer;

import br.com.unipds.invoice.messaging.event.ConfirmedPaymentEvent;
import br.com.unipds.invoice.service.OrderService;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;


@ApplicationScoped
public class ConfirmedPaymentConsumer {

	private final Logger log = Logger.getLogger(ConfirmedPaymentConsumer.class);

	@RestClient
	OrderService orderService;

	@Incoming("confirmedPayments")
	public Uni<Void> consumer(ConfirmedPaymentEvent event) {
		return orderService.invoice(event.orderId(), event.amount())
			.onItem()
			.ifNotNull()
			.invoke(s -> log.infof("Invoice created: %s", s))
			.replaceWithVoid();
	}
}
