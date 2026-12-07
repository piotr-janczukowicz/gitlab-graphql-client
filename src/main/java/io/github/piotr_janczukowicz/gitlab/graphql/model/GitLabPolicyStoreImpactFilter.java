package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPolicyStoreImpactFilter(
        @Experimental @Nullable GitLabJson policyScope,
        @Experimental @Nullable String scopeRego) {}
