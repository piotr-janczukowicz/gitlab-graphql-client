package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabQueryCiConfigFilter(
        @Nullable String sha,
        @Nullable Boolean dryRun,
        @Experimental @Nullable Boolean skipVerifyProjectSha) {}
