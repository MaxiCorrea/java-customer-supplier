package accounting.application.port;

import java.math.BigDecimal;

import accounting.domain.JournalEntry;
import accounting.domain.Money;

// Supplier

public class PaymentAccountingFacedeImpl implements PaymentAccountingFacade {

	private final JournalRepository journalRepository;
	
	public PaymentAccountingFacedeImpl(
			final JournalRepository journalRepository) {
		this.journalRepository = journalRepository;
	}
	
	@Override
	public void registerPayment(
			final String paymentId, 
			final String fromAccount, 
			final String toAccount, 
			final BigDecimal amount,
			final String currency) {
		Money money = new Money(amount, currency);
		JournalEntry entry = JournalEntry.forPayment(paymentId, currency, toAccount, money);
		entry.validateBalance();
		journalRepository.save(entry);
	}
	
}
