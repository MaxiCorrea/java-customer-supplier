package payments.domain;

import java.math.BigDecimal;

public final class Payment {

	private final String id;
	private final String debtorAccount;
	private final String creditorAccount;
	private final BigDecimal amount;
	private final String currency;
	
	public Payment(
			final String id,
			final String debtorAccount,
			final String creditorAccount,
			final BigDecimal amount,
			final String currency) {
		
		this.id = id;
		this.debtorAccount = debtorAccount;
		this.creditorAccount = creditorAccount;
		this.amount = amount;
		this.currency = currency;
	}

	public String getId() {
		return id;
	}
	
	public String getDebtorAccount() {
		return debtorAccount;
	}
	
	public String getCreditorAccount() {
		return creditorAccount;
	}
	
	public BigDecimal getAmount() {
		return amount;
	}
	
	public String getCurrency() {
		return currency;
	}
	
}


