package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsDuoWorkflowsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> workflowDefinition;
    private List<String> workflowDefinitionNot;
    private List<String> status;
    private List<String> statusNot;
    private List<String> dropReason;
    private List<String> dropReasonNot;
    private List<String> sourceType;
    private List<String> sourceTypeNot;
    private List<String> projectId;
    private List<String> projectIdNot;
    private List<String> userId;
    private List<String> userIdNot;
    private List<String> modelUsed;
    private List<String> modelUsedNot;
    private List<String> groupId;
    private Instant createdAtFrom;
    private Instant createdAtTo;
    private Integer flowTypesUsedFrom;
    private Integer flowTypesUsedTo;
    private Integer activeDaysFrom;
    private Integer activeDaysTo;

    private GitLabAnalyticsDuoWorkflowsFilterBuilder() {}

    public static GitLabAnalyticsDuoWorkflowsFilterBuilder builder() {
        return new GitLabAnalyticsDuoWorkflowsFilterBuilder();
    }

    public static GitLabAnalyticsDuoWorkflowsFilterBuilder builder(final GitLabAnalyticsDuoWorkflowsFilter from) {
        return new GitLabAnalyticsDuoWorkflowsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .workflowDefinition(from.workflowDefinition())
                .workflowDefinitionNot(from.workflowDefinitionNot())
                .status(from.status())
                .statusNot(from.statusNot())
                .dropReason(from.dropReason())
                .dropReasonNot(from.dropReasonNot())
                .sourceType(from.sourceType())
                .sourceTypeNot(from.sourceTypeNot())
                .projectId(from.projectId())
                .projectIdNot(from.projectIdNot())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .modelUsed(from.modelUsed())
                .modelUsedNot(from.modelUsedNot())
                .groupId(from.groupId())
                .createdAtFrom(from.createdAtFrom())
                .createdAtTo(from.createdAtTo())
                .flowTypesUsedFrom(from.flowTypesUsedFrom())
                .flowTypesUsedTo(from.flowTypesUsedTo())
                .activeDaysFrom(from.activeDaysFrom())
                .activeDaysTo(from.activeDaysTo());
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder workflowDefinition(final List<String> workflowDefinition) {
        this.workflowDefinition = workflowDefinition;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder workflowDefinitionNot(final List<String> workflowDefinitionNot) {
        this.workflowDefinitionNot = workflowDefinitionNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder statusNot(final List<String> statusNot) {
        this.statusNot = statusNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder dropReason(final List<String> dropReason) {
        this.dropReason = dropReason;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder dropReasonNot(final List<String> dropReasonNot) {
        this.dropReasonNot = dropReasonNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder sourceType(final List<String> sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder sourceTypeNot(final List<String> sourceTypeNot) {
        this.sourceTypeNot = sourceTypeNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder projectIdNot(final List<String> projectIdNot) {
        this.projectIdNot = projectIdNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder modelUsed(final List<String> modelUsed) {
        this.modelUsed = modelUsed;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder modelUsedNot(final List<String> modelUsedNot) {
        this.modelUsedNot = modelUsedNot;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder groupId(final List<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder createdAtFrom(final Instant createdAtFrom) {
        this.createdAtFrom = createdAtFrom;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder createdAtTo(final Instant createdAtTo) {
        this.createdAtTo = createdAtTo;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder flowTypesUsedFrom(final Integer flowTypesUsedFrom) {
        this.flowTypesUsedFrom = flowTypesUsedFrom;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder flowTypesUsedTo(final Integer flowTypesUsedTo) {
        this.flowTypesUsedTo = flowTypesUsedTo;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder activeDaysFrom(final Integer activeDaysFrom) {
        this.activeDaysFrom = activeDaysFrom;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilterBuilder activeDaysTo(final Integer activeDaysTo) {
        this.activeDaysTo = activeDaysTo;
        return this;
    }

    public GitLabAnalyticsDuoWorkflowsFilter build() {
        return new GitLabAnalyticsDuoWorkflowsFilter(descendantsScope, workflowDefinition, workflowDefinitionNot, status, statusNot, dropReason, dropReasonNot, sourceType, sourceTypeNot, projectId, projectIdNot, userId, userIdNot, modelUsed, modelUsedNot, groupId, createdAtFrom, createdAtTo, flowTypesUsedFrom, flowTypesUsedTo, activeDaysFrom, activeDaysTo);
    }
}
