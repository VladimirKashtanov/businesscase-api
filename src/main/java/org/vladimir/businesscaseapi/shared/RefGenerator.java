package org.vladimir.businesscaseapi.shared;

import org.vladimir.businesscaseapi.casegeneration.repository.BusinessCaseRepository;
import org.vladimir.businesscaseapi.shared.repository.ReplyAnalysisRepository;

import java.time.Year;

//@Service
public class RefGenerator {

    private final BusinessCaseRepository businessCaseRepository;
    private final ReplyAnalysisRepository replyAnalysisRepository;

    //@Autowired
    public RefGenerator(
            BusinessCaseRepository businessCaseRepository,
            ReplyAnalysisRepository replyAnalysisRepository
    ) {
        this.businessCaseRepository = businessCaseRepository;
        this.replyAnalysisRepository = replyAnalysisRepository;
    }

    public synchronized String generateCaseRef() {
        int currentYear = Year.now().getValue();
        String prefix = "#CASE-" +  currentYear + "-";

        String lastRef = businessCaseRepository.finLastRefByPrefix(prefix)
                .orElse(null);
        int nextNumber = extractNextNumber(lastRef, prefix);

        return prefix + String.format("%03d", nextNumber);
    }

    public synchronized String generateAnalysisRef() {
        int currentYear = Year.now().getValue();
        String prefix = "#RA-" +  currentYear + "-";

        String lstRef = replyAnalysisRepository.finLastRefByPrefix(prefix)
                .orElse(null);
        int nextNumber = extractNextNumber(lstRef, prefix);

        return prefix + String.format("%03d", nextNumber);
    }

    private int extractNextNumber(
            String lastRef,
            String prefix
    ) {
        if (lastRef == null) return 1;

        String numberPart = lastRef.substring(prefix.length());
        return Integer.parseInt(numberPart) + 1;
    }
}
