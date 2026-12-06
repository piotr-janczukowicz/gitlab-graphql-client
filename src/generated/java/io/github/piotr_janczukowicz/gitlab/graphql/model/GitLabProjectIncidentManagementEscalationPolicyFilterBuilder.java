package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIncidentManagementEscalationPolicyFilterBuilder {

    private String name;

    private GitLabProjectIncidentManagementEscalationPolicyFilterBuilder() {}

    public static GitLabProjectIncidentManagementEscalationPolicyFilterBuilder builder() {
        return new GitLabProjectIncidentManagementEscalationPolicyFilterBuilder();
    }

    public static GitLabProjectIncidentManagementEscalationPolicyFilterBuilder builder(final GitLabProjectIncidentManagementEscalationPolicyFilter from) {
        return new GitLabProjectIncidentManagementEscalationPolicyFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectIncidentManagementEscalationPolicyFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectIncidentManagementEscalationPolicyFilter build() {
        return new GitLabProjectIncidentManagementEscalationPolicyFilter(name);
    }
}
