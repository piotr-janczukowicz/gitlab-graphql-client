package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectDuoWorkflowWorkflowsFilterBuilder {

    private String projectPath;
    private String projectId;
    private String namespaceId;
    private String mergeRequestIid;
    private String type;
    private List<String> excludeTypes;
    private List<GitLabDuoWorkflowSourceType> excludeSourceTypes;
    private Boolean excludeCreatedInteractiveCliSessions;
    private GitLabDuoWorkflowsWorkflowSort sort;
    private GitLabWorkflowEnvironment environment;
    private String workflowId;
    private List<String> ids;
    private String search;
    private GitLabDuoWorkflowStatusGroup statusGroup;
    private List<GitLabDuoWorkflowStatus> statuses;
    private Instant updatedAfter;
    private String workItemIid;

    private GitLabProjectDuoWorkflowWorkflowsFilterBuilder() {}

    public static GitLabProjectDuoWorkflowWorkflowsFilterBuilder builder() {
        return new GitLabProjectDuoWorkflowWorkflowsFilterBuilder();
    }

    public static GitLabProjectDuoWorkflowWorkflowsFilterBuilder builder(final GitLabProjectDuoWorkflowWorkflowsFilter from) {
        return new GitLabProjectDuoWorkflowWorkflowsFilterBuilder()
                .projectPath(from.projectPath())
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .mergeRequestIid(from.mergeRequestIid())
                .type(from.type())
                .excludeTypes(from.excludeTypes())
                .excludeSourceTypes(from.excludeSourceTypes())
                .excludeCreatedInteractiveCliSessions(from.excludeCreatedInteractiveCliSessions())
                .sort(from.sort())
                .environment(from.environment())
                .workflowId(from.workflowId())
                .ids(from.ids())
                .search(from.search())
                .statusGroup(from.statusGroup())
                .statuses(from.statuses())
                .updatedAfter(from.updatedAfter())
                .workItemIid(from.workItemIid());
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder mergeRequestIid(final String mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder excludeTypes(final List<String> excludeTypes) {
        this.excludeTypes = excludeTypes;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder excludeSourceTypes(final List<GitLabDuoWorkflowSourceType> excludeSourceTypes) {
        this.excludeSourceTypes = excludeSourceTypes;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder excludeCreatedInteractiveCliSessions(final Boolean excludeCreatedInteractiveCliSessions) {
        this.excludeCreatedInteractiveCliSessions = excludeCreatedInteractiveCliSessions;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder sort(final GitLabDuoWorkflowsWorkflowSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder environment(final GitLabWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder statusGroup(final GitLabDuoWorkflowStatusGroup statusGroup) {
        this.statusGroup = statusGroup;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder statuses(final List<GitLabDuoWorkflowStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilterBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabProjectDuoWorkflowWorkflowsFilter build() {
        return new GitLabProjectDuoWorkflowWorkflowsFilter(projectPath, projectId, namespaceId, mergeRequestIid, type, excludeTypes, excludeSourceTypes, excludeCreatedInteractiveCliSessions, sort, environment, workflowId, ids, search, statusGroup, statuses, updatedAfter, workItemIid);
    }
}
