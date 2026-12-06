package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabCiRunnerManagersFilter(
        @Nullable String systemId, @Nullable GitLabCiRunnerStatus status) {}
