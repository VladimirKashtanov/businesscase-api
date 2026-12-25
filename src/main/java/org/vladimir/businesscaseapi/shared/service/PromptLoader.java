package org.vladimir.businesscaseapi.shared.service;

import org.springframework.core.io.Resource;

public interface PromptLoader {

  /**
   * Load prompt string from resource.
   *
   * @param resource prompt resource
   * @return prompt string
   */
  String loadPrompt(Resource resource);
}
