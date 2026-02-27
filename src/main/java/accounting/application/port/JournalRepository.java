package accounting.application.port;

import accounting.domain.JournalEntry;

public interface JournalRepository {

	void save(JournalEntry entry);
	
}
