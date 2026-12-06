package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEscalationPolicyUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private List<GitLabEscalationRuleInput> rules;

    private GitLabEscalationPolicyUpdateInputBuilder() {}

    public static GitLabEscalationPolicyUpdateInputBuilder builder() {
        return new GitLabEscalationPolicyUpdateInputBuilder();
    }

    public static GitLabEscalationPolicyUpdateInputBuilder builder(final GitLabEscalationPolicyUpdateInput from) {
        return new GitLabEscalationPolicyUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .rules(from.rules());
    }

    public GitLabEscalationPolicyUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEscalationPolicyUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEscalationPolicyUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabEscalationPolicyUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabEscalationPolicyUpdateInputBuilder rules(final List<GitLabEscalationRuleInput> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabEscalationPolicyUpdateInput build() {
        return new GitLabEscalationPolicyUpdateInput(clientMutationId, id, name, description, rules);
    }
}
