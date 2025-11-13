package br.com.unipds.payments.events;

import java.math.BigDecimal;

public record ConfirmedPaymentEvent(
	Long paymentId,
	Long orderId,
	BigDecimal amount
) {
	@Override
	public String toString() {
		return "ConfirmedPaymentEvent{" +
			"paymentId=" + paymentId +
			", orderId=" + orderId +
			", amount=" + amount +
			'}';
	}
}
