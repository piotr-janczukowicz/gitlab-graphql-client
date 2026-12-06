package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupScanResultPoliciesFilter(
        @Nullable GitLabSecurityPolicyRelationType relationship,
        @Nullable Boolean includeUnscoped,
        @Nullable Boolean deduplicatePolicies) {}
