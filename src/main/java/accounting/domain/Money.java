package accounting.domain;

import java.math.BigDecimal;
import java.util.Objects;

public final class Money {

	private final BigDecimal amount;
	private final String currency;

	public Money(
			final BigDecimal amount,
			final String currency) {
		ensureNotNegative(amount);
		this.amount = amount;
		this.currency = currency;
	}
	
	private void ensureNotNegative(
			final BigDecimal amount) {
		if(amount.signum() < 0 ) {
			String msg = "Amount cannot be negative!";
			throw new IllegalArgumentException(msg);
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(amount, currency);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass())
			return false;
		Money other = (Money) obj;
		return Objects.equals(amount, other.amount) && 
			   Objects.equals(currency, other.currency);
	}
	
}
