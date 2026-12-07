package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiFlowTriggerCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String userId;
    private String description;
    private List<Integer> eventTypes;
    private GitLabJson filter;
    private GitLabJson goals;
    private String statusOnFinish;
    private Boolean readyMergeRequestsOnFinish;
    private String configPath;
    private String aiCatalogItemConsumerId;
    private Boolean active;

    private GitLabAiFlowTriggerCreateInputBuilder() {}

    public static GitLabAiFlowTriggerCreateInputBuilder builder() {
        return new GitLabAiFlowTriggerCreateInputBuilder();
    }

    public static GitLabAiFlowTriggerCreateInputBuilder builder(final GitLabAiFlowTriggerCreateInput from) {
        return new GitLabAiFlowTriggerCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .userId(from.userId())
                .description(from.description())
                .eventTypes(from.eventTypes())
                .filter(from.filter())
                .goals(from.goals())
                .statusOnFinish(from.statusOnFinish())
                .readyMergeRequestsOnFinish(from.readyMergeRequestsOnFinish())
                .configPath(from.configPath())
                .aiCatalogItemConsumerId(from.aiCatalogItemConsumerId())
                .active(from.active());
    }

    public GitLabAiFlowTriggerCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder eventTypes(final List<Integer> eventTypes) {
        this.eventTypes = eventTypes;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder filter(final GitLabJson filter) {
        this.filter = filter;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder goals(final GitLabJson goals) {
        this.goals = goals;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder statusOnFinish(final String statusOnFinish) {
        this.statusOnFinish = statusOnFinish;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder readyMergeRequestsOnFinish(final Boolean readyMergeRequestsOnFinish) {
        this.readyMergeRequestsOnFinish = readyMergeRequestsOnFinish;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder configPath(final String configPath) {
        this.configPath = configPath;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder aiCatalogItemConsumerId(final String aiCatalogItemConsumerId) {
        this.aiCatalogItemConsumerId = aiCatalogItemConsumerId;
        return this;
    }

    public GitLabAiFlowTriggerCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAiFlowTriggerCreateInput build() {
        return new GitLabAiFlowTriggerCreateInput(clientMutationId, projectPath, groupPath, userId, description, eventTypes, filter, goals, statusOnFinish, readyMergeRequestsOnFinish, configPath, aiCatalogItemConsumerId, active);
    }
}
