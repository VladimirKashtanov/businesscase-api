package org.vladimir.businesscaseapi.shared.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.vladimir.businesscaseapi.shared.service.PromptLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
public class FilePromptLoader implements PromptLoader {

  /**
   * {@inheritDoc}
   *
   * @throws IllegalArgumentException if resource is not FileSystemResource
   * @throws RuntimeException if file reading failed
   */
  @Override
  public String loadPrompt(Resource resource) {

    if (!(resource instanceof FileSystemResource fileResource)) {
        throw new IllegalArgumentException(
            "Resource is not a file resource: type=" + resource.getClass().getName());
    }

    try {
        var promptString = fileResource.getContentAsString(StandardCharsets.UTF_8);

        log.info("Prompt loaded successfully: resourceName={}", fileResource.getFilename());
        return promptString;
    } catch (IOException e) {
        throw new RuntimeException("Failed to load prompt from file resource", e);
    }
  }
}
