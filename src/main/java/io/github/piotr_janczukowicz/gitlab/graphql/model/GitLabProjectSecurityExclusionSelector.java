package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectSecurityExclusionSelector {

    boolean active();

    Instant createdAt();

    @Nullable String description();

    String id();

    GitLabExclusionScannerEnum scanner();

    GitLabExclusionTypeEnum type();

    Instant updatedAt();

    String value();
}
