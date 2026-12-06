package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabExternalIssueSelector {

    @Nullable Instant createdAt();

    @Nullable String externalTracker();

    @Nullable String relativeReference();

    @Nullable String status();

    @Nullable String title();

    @Nullable Instant updatedAt();

    @Nullable String webUrl();
}
