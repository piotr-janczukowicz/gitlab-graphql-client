package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPolicyStorePolicyEvaluationsFilter(
        @Experimental @Nullable Integer policyId,
        @Experimental @Nullable GitLabGovernPolicyEvaluationMode mode,
        @Experimental @Nullable GitLabGovernPolicyEvaluationVerdict verdict,
        @Experimental @Nullable Instant evaluatedAfter,
        @Experimental @Nullable Instant evaluatedBefore) {}
