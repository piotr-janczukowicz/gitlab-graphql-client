package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabWorkItemWidgetEscalationPolicyInputBuilder {

    private OptionalNull<String> escalationPolicyId;

    private GitLabWorkItemWidgetEscalationPolicyInputBuilder() {}

    public static GitLabWorkItemWidgetEscalationPolicyInputBuilder builder() {
        return new GitLabWorkItemWidgetEscalationPolicyInputBuilder();
    }

    public static GitLabWorkItemWidgetEscalationPolicyInputBuilder builder(final GitLabWorkItemWidgetEscalationPolicyInput from) {
        return new GitLabWorkItemWidgetEscalationPolicyInputBuilder()
                .escalationPolicyId(from.escalationPolicyId());
    }

    public GitLabWorkItemWidgetEscalationPolicyInputBuilder escalationPolicyId(final OptionalNull<String> escalationPolicyId) {
        this.escalationPolicyId = escalationPolicyId;
        return this;
    }

    public GitLabWorkItemWidgetEscalationPolicyInput build() {
        return new GitLabWorkItemWidgetEscalationPolicyInput(escalationPolicyId);
    }
}
