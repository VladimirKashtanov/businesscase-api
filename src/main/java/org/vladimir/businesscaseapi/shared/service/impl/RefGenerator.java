package org.vladimir.businesscaseapi.shared.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.vladimir.businesscaseapi.businesscase.repository.BusinessCaseRepository;
import org.vladimir.businesscaseapi.shared.repository.ReplyAnalysisRepository;

import java.time.Year;
import java.time.ZoneId;
import java.util.Optional;
import java.util.function.Function;

@Service
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class RefGenerator {

  private final BusinessCaseRepository businessCaseRepository;
  private final ReplyAnalysisRepository replyAnalysisRepository;

  private static final Object CASE_LOCK = new Object();
  private static final Object REPLY_LOCK = new Object();
  private static final ZoneId ZONE_ID = ZoneId.of("Europe/Moscow");

  /**
   * Generate unique ref for business case.
   *
   * @return string contains unique case ref
   */
  public String generateCaseRef() {
    synchronized (CASE_LOCK) {
        return generateRef("CASE", businessCaseRepository::findLastRefByPrefix);
    }
  }

  /**
   * Generate unique ref for reply analysis.
   *
   * @return string contains unique reply ref
   */
  public String generateAnalysisRef() {
    synchronized (REPLY_LOCK) {
        return generateRef("RA", replyAnalysisRepository::findLastRefByPrefix);
    }
  }

  private String generateRef(String typePrefix, Function<String, Optional<String>> lastRefFinder) {

    int currentYear = Year.now(ZONE_ID).getValue();
    String prefix = typePrefix + "-" + currentYear + "-";

    int nextNumber = lastRefFinder.apply(prefix + "%")
        .map(lastRef -> extractNextNumber(lastRef, prefix))
        .orElse(1);

    return prefix + String.format("%03d", nextNumber);
  }

  private int extractNextNumber(String lastRef, String prefix) {

    String numberPart = lastRef.substring(prefix.length());
    return Integer.parseInt(numberPart) + 1;
  }
}
