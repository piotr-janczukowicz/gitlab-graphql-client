package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSecurityPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private GitLabPolicyType type;
    private Boolean enabled;

    private GitLabGroupSecurityPoliciesFilterBuilder() {}

    public static GitLabGroupSecurityPoliciesFilterBuilder builder() {
        return new GitLabGroupSecurityPoliciesFilterBuilder();
    }

    public static GitLabGroupSecurityPoliciesFilterBuilder builder(final GitLabGroupSecurityPoliciesFilter from) {
        return new GitLabGroupSecurityPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .type(from.type())
                .enabled(from.enabled());
    }

    public GitLabGroupSecurityPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupSecurityPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupSecurityPoliciesFilterBuilder type(final GitLabPolicyType type) {
        this.type = type;
        return this;
    }

    public GitLabGroupSecurityPoliciesFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabGroupSecurityPoliciesFilter build() {
        return new GitLabGroupSecurityPoliciesFilter(relationship, includeUnscoped, type, enabled);
    }
}
