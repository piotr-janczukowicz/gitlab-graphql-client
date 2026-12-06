package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPolicyStorePolicyEvaluationsFilterBuilder {

    private Integer policyId;
    private GitLabGovernPolicyEvaluationMode mode;
    private GitLabGovernPolicyEvaluationVerdict verdict;
    private Instant evaluatedAfter;
    private Instant evaluatedBefore;

    private GitLabPolicyStorePolicyEvaluationsFilterBuilder() {}

    public static GitLabPolicyStorePolicyEvaluationsFilterBuilder builder() {
        return new GitLabPolicyStorePolicyEvaluationsFilterBuilder();
    }

    public static GitLabPolicyStorePolicyEvaluationsFilterBuilder builder(final GitLabPolicyStorePolicyEvaluationsFilter from) {
        return new GitLabPolicyStorePolicyEvaluationsFilterBuilder()
                .policyId(from.policyId())
                .mode(from.mode())
                .verdict(from.verdict())
                .evaluatedAfter(from.evaluatedAfter())
                .evaluatedBefore(from.evaluatedBefore());
    }

    public GitLabPolicyStorePolicyEvaluationsFilterBuilder policyId(final Integer policyId) {
        this.policyId = policyId;
        return this;
    }

    public GitLabPolicyStorePolicyEvaluationsFilterBuilder mode(final GitLabGovernPolicyEvaluationMode mode) {
        this.mode = mode;
        return this;
    }

    public GitLabPolicyStorePolicyEvaluationsFilterBuilder verdict(final GitLabGovernPolicyEvaluationVerdict verdict) {
        this.verdict = verdict;
        return this;
    }

    public GitLabPolicyStorePolicyEvaluationsFilterBuilder evaluatedAfter(final Instant evaluatedAfter) {
        this.evaluatedAfter = evaluatedAfter;
        return this;
    }

    public GitLabPolicyStorePolicyEvaluationsFilterBuilder evaluatedBefore(final Instant evaluatedBefore) {
        this.evaluatedBefore = evaluatedBefore;
        return this;
    }

    public GitLabPolicyStorePolicyEvaluationsFilter build() {
        return new GitLabPolicyStorePolicyEvaluationsFilter(policyId, mode, verdict, evaluatedAfter, evaluatedBefore);
    }
}
