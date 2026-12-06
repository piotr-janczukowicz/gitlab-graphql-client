package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityFindingTokenStatusSelector {

    Instant createdAt();

    String id();

    @Nullable Instant lastVerifiedAt();

    GitLabVulnerabilityFindingTokenStatusState status();

    Instant updatedAt();
}
