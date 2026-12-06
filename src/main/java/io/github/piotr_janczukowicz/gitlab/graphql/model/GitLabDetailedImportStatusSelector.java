package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabDetailedImportStatusSelector {

    @Nullable String id();

    @Nullable String lastError();

    @Nullable Instant lastSuccessfulUpdateAt();

    @Nullable Instant lastUpdateAt();

    @Nullable Instant lastUpdateStartedAt();

    @Nullable String status();

    @Nullable String url();
}
