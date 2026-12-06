package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private GitLabPolicyType type;
    private Boolean enabled;

    private GitLabProjectSecurityPoliciesFilterBuilder() {}

    public static GitLabProjectSecurityPoliciesFilterBuilder builder() {
        return new GitLabProjectSecurityPoliciesFilterBuilder();
    }

    public static GitLabProjectSecurityPoliciesFilterBuilder builder(final GitLabProjectSecurityPoliciesFilter from) {
        return new GitLabProjectSecurityPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .type(from.type())
                .enabled(from.enabled());
    }

    public GitLabProjectSecurityPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectSecurityPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectSecurityPoliciesFilterBuilder type(final GitLabPolicyType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSecurityPoliciesFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabProjectSecurityPoliciesFilter build() {
        return new GitLabProjectSecurityPoliciesFilter(relationship, includeUnscoped, type, enabled);
    }
}
