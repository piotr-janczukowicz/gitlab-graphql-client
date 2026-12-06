package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupOrganizationStateCountsFilter(
        @Nullable String search, @Nullable GitLabCustomerRelationsOrganizationState state) {}
