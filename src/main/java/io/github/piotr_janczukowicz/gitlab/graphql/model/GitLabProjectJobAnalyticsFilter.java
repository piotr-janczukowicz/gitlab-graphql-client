package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectJobAnalyticsFilter(
        @Nullable String nameSearch,
        @Nullable GitLabCiJobAnalyticsSort sort,
        @Nullable GitLabCiPipelineSources source,
        @Nullable String ref,
        @Nullable Instant fromTime,
        @Nullable Instant toTime) {}
