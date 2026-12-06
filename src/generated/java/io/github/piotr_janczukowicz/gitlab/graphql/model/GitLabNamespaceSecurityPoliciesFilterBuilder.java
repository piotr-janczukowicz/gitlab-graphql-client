package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceSecurityPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private GitLabPolicyType type;
    private Boolean enabled;

    private GitLabNamespaceSecurityPoliciesFilterBuilder() {}

    public static GitLabNamespaceSecurityPoliciesFilterBuilder builder() {
        return new GitLabNamespaceSecurityPoliciesFilterBuilder();
    }

    public static GitLabNamespaceSecurityPoliciesFilterBuilder builder(final GitLabNamespaceSecurityPoliciesFilter from) {
        return new GitLabNamespaceSecurityPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .type(from.type())
                .enabled(from.enabled());
    }

    public GitLabNamespaceSecurityPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespaceSecurityPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespaceSecurityPoliciesFilterBuilder type(final GitLabPolicyType type) {
        this.type = type;
        return this;
    }

    public GitLabNamespaceSecurityPoliciesFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabNamespaceSecurityPoliciesFilter build() {
        return new GitLabNamespaceSecurityPoliciesFilter(relationship, includeUnscoped, type, enabled);
    }
}
