package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder {

    private String name;

    private GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder() {}

    public static GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder builder() {
        return new GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder();
    }

    public static GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder builder(final GitLabProjectIncidentManagementEscalationPoliciesFilter from) {
        return new GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectIncidentManagementEscalationPoliciesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectIncidentManagementEscalationPoliciesFilter build() {
        return new GitLabProjectIncidentManagementEscalationPoliciesFilter(name);
    }
}
