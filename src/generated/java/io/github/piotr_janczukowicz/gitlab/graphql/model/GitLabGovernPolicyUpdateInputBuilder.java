package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGovernPolicyUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private List<GitLabJson> actions;
    private GitLabJson policyScope;
    private String scopeRego;
    private String mode;
    private String lifecycleState;
    private String organizationId;
    private String groupPath;
    private Integer policyId;
    private String name;
    private String triggerType;
    private List<GitLabJson> rules;

    private GitLabGovernPolicyUpdateInputBuilder() {}

    public static GitLabGovernPolicyUpdateInputBuilder builder() {
        return new GitLabGovernPolicyUpdateInputBuilder();
    }

    public static GitLabGovernPolicyUpdateInputBuilder builder(final GitLabGovernPolicyUpdateInput from) {
        return new GitLabGovernPolicyUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .actions(from.actions())
                .policyScope(from.policyScope())
                .scopeRego(from.scopeRego())
                .mode(from.mode())
                .lifecycleState(from.lifecycleState())
                .organizationId(from.organizationId())
                .groupPath(from.groupPath())
                .policyId(from.policyId())
                .name(from.name())
                .triggerType(from.triggerType())
                .rules(from.rules());
    }

    public GitLabGovernPolicyUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder actions(final List<GitLabJson> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder policyScope(final GitLabJson policyScope) {
        this.policyScope = policyScope;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder scopeRego(final String scopeRego) {
        this.scopeRego = scopeRego;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder mode(final String mode) {
        this.mode = mode;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder lifecycleState(final String lifecycleState) {
        this.lifecycleState = lifecycleState;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder policyId(final Integer policyId) {
        this.policyId = policyId;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder triggerType(final String triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabGovernPolicyUpdateInputBuilder rules(final List<GitLabJson> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabGovernPolicyUpdateInput build() {
        return new GitLabGovernPolicyUpdateInput(clientMutationId, description, actions, policyScope, scopeRego, mode, lifecycleState, organizationId, groupPath, policyId, name, triggerType, rules);
    }
}
