package payments.application;

import java.math.BigDecimal;

import accounting.application.port.PaymentAccountingFacade;
import payments.domain.Payment;

// Customer

public final class PaymentService {

	private final PaymentAccountingFacade facade;
	
	public PaymentService(
			final PaymentAccountingFacade facade) {
		this.facade = facade;
	}
	
	public void processPayment(
			final Payment payment) {
		
		// Payment logic 
		
		String paymentId = payment.getId();
		String fromAccount = payment.getDebtorAccount();
		String toAccount = payment.getCreditorAccount();
		BigDecimal amount = payment.getAmount();
		String currency = payment.getCurrency();
		facade.registerPayment(paymentId, fromAccount, toAccount, amount, currency);
	}
	
}
