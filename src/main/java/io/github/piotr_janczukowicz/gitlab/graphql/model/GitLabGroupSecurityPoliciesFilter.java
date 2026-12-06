package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupSecurityPoliciesFilter(
        @Nullable GitLabSecurityPolicyRelationType relationship,
        @Nullable Boolean includeUnscoped,
        @Nullable GitLabPolicyType type,
        @Nullable Boolean enabled) {}
