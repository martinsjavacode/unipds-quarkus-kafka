package br.com.unipds.invoice.service;

import br.com.unipds.invoice.dto.OrderDTO;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.math.BigDecimal;

@Path("/orders")
@RegisterRestClient
public interface OrderService {

	@GET
	@Path("/{id}")
	Uni<OrderDTO> getOrderById(@PathParam("id") Long id);

	default Uni<String> invoice(Long orderId, BigDecimal amount) {
		return getOrderById(orderId).onItem()
				.transform(order -> """
						<xml>
							<valor>%s</valor>
							<cliente>
								<nome>%s</nome>
								<cpf>%s</cpf>
								<celular>%s</celular>
								<endereco>%s</endereco>
							</cliente>
						</xml>
						""".formatted(
						amount,
						order.client.name,
						order.client.document,
						order.client.phone,
						order.client.address
				));
	}
}
