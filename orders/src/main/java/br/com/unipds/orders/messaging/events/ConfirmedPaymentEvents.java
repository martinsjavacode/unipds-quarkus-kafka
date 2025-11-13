package br.com.unipds.orders.messaging.events;

public class ConfirmedPaymentEvents {
	public Long paymentId;
	public Long orderId;

	@Override
	public String toString() {
		return "ConfirmedPaymentEvents{" +
			"paymentId=" + paymentId +
			", orderId=" + orderId +
			'}';
	}
}
