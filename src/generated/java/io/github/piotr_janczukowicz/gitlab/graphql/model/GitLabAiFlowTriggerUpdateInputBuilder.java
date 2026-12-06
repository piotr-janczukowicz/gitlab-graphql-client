package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiFlowTriggerUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String userId;
    private String description;
    private List<Integer> eventTypes;
    private String configPath;
    private String aiCatalogItemConsumerId;
    private GitLabJson filter;
    private GitLabJson goals;
    private String statusOnFinish;
    private Boolean readyMergeRequestsOnFinish;
    private Boolean active;

    private GitLabAiFlowTriggerUpdateInputBuilder() {}

    public static GitLabAiFlowTriggerUpdateInputBuilder builder() {
        return new GitLabAiFlowTriggerUpdateInputBuilder();
    }

    public static GitLabAiFlowTriggerUpdateInputBuilder builder(final GitLabAiFlowTriggerUpdateInput from) {
        return new GitLabAiFlowTriggerUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .userId(from.userId())
                .description(from.description())
                .eventTypes(from.eventTypes())
                .configPath(from.configPath())
                .aiCatalogItemConsumerId(from.aiCatalogItemConsumerId())
                .filter(from.filter())
                .goals(from.goals())
                .statusOnFinish(from.statusOnFinish())
                .readyMergeRequestsOnFinish(from.readyMergeRequestsOnFinish())
                .active(from.active());
    }

    public GitLabAiFlowTriggerUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder eventTypes(final List<Integer> eventTypes) {
        this.eventTypes = eventTypes;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder configPath(final String configPath) {
        this.configPath = configPath;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder aiCatalogItemConsumerId(final String aiCatalogItemConsumerId) {
        this.aiCatalogItemConsumerId = aiCatalogItemConsumerId;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder filter(final GitLabJson filter) {
        this.filter = filter;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder goals(final GitLabJson goals) {
        this.goals = goals;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder statusOnFinish(final String statusOnFinish) {
        this.statusOnFinish = statusOnFinish;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder readyMergeRequestsOnFinish(final Boolean readyMergeRequestsOnFinish) {
        this.readyMergeRequestsOnFinish = readyMergeRequestsOnFinish;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAiFlowTriggerUpdateInput build() {
        return new GitLabAiFlowTriggerUpdateInput(clientMutationId, id, userId, description, eventTypes, configPath, aiCatalogItemConsumerId, filter, goals, statusOnFinish, readyMergeRequestsOnFinish, active);
    }
}
