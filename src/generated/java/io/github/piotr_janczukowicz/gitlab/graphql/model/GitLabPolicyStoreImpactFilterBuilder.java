package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPolicyStoreImpactFilterBuilder {

    private String policyId;

    private GitLabPolicyStoreImpactFilterBuilder() {}

    public static GitLabPolicyStoreImpactFilterBuilder builder() {
        return new GitLabPolicyStoreImpactFilterBuilder();
    }

    public static GitLabPolicyStoreImpactFilterBuilder builder(final GitLabPolicyStoreImpactFilter from) {
        return new GitLabPolicyStoreImpactFilterBuilder()
                .policyId(from.policyId());
    }

    public GitLabPolicyStoreImpactFilterBuilder policyId(final String policyId) {
        this.policyId = policyId;
        return this;
    }

    public GitLabPolicyStoreImpactFilter build() {
        return new GitLabPolicyStoreImpactFilter(policyId);
    }
}
