package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabQueryRunnerSetupFilter(
        @Deprecated(since = "13.11") @Nullable String projectId,
        @Deprecated(since = "13.11") @Nullable String groupId) {}
