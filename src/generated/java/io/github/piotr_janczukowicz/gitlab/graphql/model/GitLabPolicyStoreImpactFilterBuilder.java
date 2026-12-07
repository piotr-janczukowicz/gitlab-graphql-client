package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPolicyStoreImpactFilterBuilder {

    private GitLabJson policyScope;
    private String scopeRego;

    private GitLabPolicyStoreImpactFilterBuilder() {}

    public static GitLabPolicyStoreImpactFilterBuilder builder() {
        return new GitLabPolicyStoreImpactFilterBuilder();
    }

    public static GitLabPolicyStoreImpactFilterBuilder builder(final GitLabPolicyStoreImpactFilter from) {
        return new GitLabPolicyStoreImpactFilterBuilder()
                .policyScope(from.policyScope())
                .scopeRego(from.scopeRego());
    }

    public GitLabPolicyStoreImpactFilterBuilder policyScope(final GitLabJson policyScope) {
        this.policyScope = policyScope;
        return this;
    }

    public GitLabPolicyStoreImpactFilterBuilder scopeRego(final String scopeRego) {
        this.scopeRego = scopeRego;
        return this;
    }

    public GitLabPolicyStoreImpactFilter build() {
        return new GitLabPolicyStoreImpactFilter(policyScope, scopeRego);
    }
}
