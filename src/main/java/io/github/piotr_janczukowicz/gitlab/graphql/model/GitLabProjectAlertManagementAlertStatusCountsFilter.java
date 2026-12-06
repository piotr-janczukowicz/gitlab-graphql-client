package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectAlertManagementAlertStatusCountsFilter(
        @Nullable String search, @Nullable String assigneeUsername) {}
