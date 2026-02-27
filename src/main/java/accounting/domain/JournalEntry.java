package accounting.domain;

import java.util.ArrayList;
import java.util.List;

public final class JournalEntry {

	public static JournalEntry forPayment(
			final String paymentId,
			final String fromAcocunt,
			final String toAccount,
			final Money money) {
		JournalEntry entry = new JournalEntry(paymentId);
		entry.lines.add(new LadgerLine(fromAcocunt, money, LedgerType.DEBIT));
		entry.lines.add(new LadgerLine(toAccount, money, LedgerType.CREDIT));
		return entry;
	}
	
	private final String referenceId;
	private final List<LadgerLine> lines;
	
	public JournalEntry(
			final String referenceId) {
		this.referenceId = referenceId;
		this.lines = new ArrayList<>();
	}
	
	public void validateBalance() {
		if(this.lines.size() != 2) {
			String msg = "Entry not balanced";
			throw new IllegalStateException(msg);
		}
	}
	
	public String getReferenceId() {
		return referenceId;
	}
	
	public List<LadgerLine> getLines() {
		return List.copyOf(lines);
	}
	
}
