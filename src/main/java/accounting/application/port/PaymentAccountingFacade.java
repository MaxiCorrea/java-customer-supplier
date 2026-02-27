package accounting.application.port;

import java.math.BigDecimal;

public interface PaymentAccountingFacade {

	void registerPayment(
			String paymentId,
			String fromAccount,
			String toAccount,
			BigDecimal amount,
			String currency);
	
}
