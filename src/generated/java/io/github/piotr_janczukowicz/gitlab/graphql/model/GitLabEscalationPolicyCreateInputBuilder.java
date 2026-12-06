package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEscalationPolicyCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String description;
    private List<GitLabEscalationRuleInput> rules;

    private GitLabEscalationPolicyCreateInputBuilder() {}

    public static GitLabEscalationPolicyCreateInputBuilder builder() {
        return new GitLabEscalationPolicyCreateInputBuilder();
    }

    public static GitLabEscalationPolicyCreateInputBuilder builder(final GitLabEscalationPolicyCreateInput from) {
        return new GitLabEscalationPolicyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .description(from.description())
                .rules(from.rules());
    }

    public GitLabEscalationPolicyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEscalationPolicyCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabEscalationPolicyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEscalationPolicyCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEscalationPolicyCreateInputBuilder rules(final List<GitLabEscalationRuleInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabEscalationPolicyCreateInput build() {
        return new GitLabEscalationPolicyCreateInput(clientMutationId, projectPath, name, description, rules);
    }
}
