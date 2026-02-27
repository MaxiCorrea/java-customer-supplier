package accounting.domain;

public final class LadgerLine {

	private final String accountId;
	private final Money money;
	private final LedgerType ledgerType;
	
	public LadgerLine(
			final String accountId,
			final Money money,
			final LedgerType ledgerType) {
		this.accountId = accountId;
		this.money = money;
		this.ledgerType = ledgerType;
	}
	
	public String getAccountId() {
		return accountId;
	}
	
	public Money getMoney() {
		return money;
	}
	
	public LedgerType getLedgerType() {
		return ledgerType;
	}
	
}
