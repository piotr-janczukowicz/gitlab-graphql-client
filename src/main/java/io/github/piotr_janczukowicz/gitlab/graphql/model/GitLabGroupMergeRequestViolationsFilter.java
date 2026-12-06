package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupMergeRequestViolationsFilter(
        @Nullable GitLabComplianceViolationSort sort,
        @Nullable GitLabComplianceViolationInput filters) {}
