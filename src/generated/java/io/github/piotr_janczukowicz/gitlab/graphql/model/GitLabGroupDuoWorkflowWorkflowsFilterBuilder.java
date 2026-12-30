package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupDuoWorkflowWorkflowsFilterBuilder {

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

    private GitLabGroupDuoWorkflowWorkflowsFilterBuilder() {}

    public static GitLabGroupDuoWorkflowWorkflowsFilterBuilder builder() {
        return new GitLabGroupDuoWorkflowWorkflowsFilterBuilder();
    }

    public static GitLabGroupDuoWorkflowWorkflowsFilterBuilder builder(final GitLabGroupDuoWorkflowWorkflowsFilter from) {
        return new GitLabGroupDuoWorkflowWorkflowsFilterBuilder()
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

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder mergeRequestIid(final String mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder excludeTypes(final List<String> excludeTypes) {
        this.excludeTypes = excludeTypes;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder excludeSourceTypes(final List<GitLabDuoWorkflowSourceType> excludeSourceTypes) {
        this.excludeSourceTypes = excludeSourceTypes;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder excludeCreatedInteractiveCliSessions(final Boolean excludeCreatedInteractiveCliSessions) {
        this.excludeCreatedInteractiveCliSessions = excludeCreatedInteractiveCliSessions;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder sort(final GitLabDuoWorkflowsWorkflowSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder environment(final GitLabWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder statusGroup(final GitLabDuoWorkflowStatusGroup statusGroup) {
        this.statusGroup = statusGroup;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder statuses(final List<GitLabDuoWorkflowStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilterBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabGroupDuoWorkflowWorkflowsFilter build() {
        return new GitLabGroupDuoWorkflowWorkflowsFilter(projectPath, projectId, namespaceId, mergeRequestIid, type, excludeTypes, excludeSourceTypes, excludeCreatedInteractiveCliSessions, sort, environment, workflowId, ids, search, statusGroup, statuses, updatedAfter, workItemIid);
    }
}
