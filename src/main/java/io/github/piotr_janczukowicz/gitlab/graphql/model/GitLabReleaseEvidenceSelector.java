package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabReleaseEvidenceSelector {

    @Nullable Instant collectedAt();

    @Nullable String filepath();

    String id();

    @Nullable String sha();
}
