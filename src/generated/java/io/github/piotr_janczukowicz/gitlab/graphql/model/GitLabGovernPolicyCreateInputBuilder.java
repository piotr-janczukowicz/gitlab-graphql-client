package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGovernPolicyCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private List<GitLabJson> actions;
    private GitLabJson policyScope;
    private String scopeRego;
    private String mode;
    private String lifecycleState;
    private String organizationId;
    private String groupPath;
    private String name;
    private String triggerType;
    private List<GitLabJson> rules;

    private GitLabGovernPolicyCreateInputBuilder() {}

    public static GitLabGovernPolicyCreateInputBuilder builder() {
        return new GitLabGovernPolicyCreateInputBuilder();
    }

    public static GitLabGovernPolicyCreateInputBuilder builder(final GitLabGovernPolicyCreateInput from) {
        return new GitLabGovernPolicyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .actions(from.actions())
                .policyScope(from.policyScope())
                .scopeRego(from.scopeRego())
                .mode(from.mode())
                .lifecycleState(from.lifecycleState())
                .organizationId(from.organizationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .triggerType(from.triggerType())
                .rules(from.rules());
    }

    public GitLabGovernPolicyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder actions(final List<GitLabJson> actions) {
        this.actions = actions;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder policyScope(final GitLabJson policyScope) {
        this.policyScope = policyScope;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder scopeRego(final String scopeRego) {
        this.scopeRego = scopeRego;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder mode(final String mode) {
        this.mode = mode;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder lifecycleState(final String lifecycleState) {
        this.lifecycleState = lifecycleState;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder triggerType(final String triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabGovernPolicyCreateInputBuilder rules(final List<GitLabJson> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabGovernPolicyCreateInput build() {
        return new GitLabGovernPolicyCreateInput(clientMutationId, description, actions, policyScope, scopeRego, mode, lifecycleState, organizationId, groupPath, name, triggerType, rules);
    }
}
