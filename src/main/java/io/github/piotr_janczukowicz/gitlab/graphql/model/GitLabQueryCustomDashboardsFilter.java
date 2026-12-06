package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabQueryCustomDashboardsFilter(
        @Nullable String organizationId,
        @Nullable String namespaceId,
        @Nullable String createdById,
        @Nullable String search,
        @Nullable GitLabCustomDashboardScope scope) {}
