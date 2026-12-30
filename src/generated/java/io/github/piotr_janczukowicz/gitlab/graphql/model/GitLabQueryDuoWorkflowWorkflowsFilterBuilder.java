package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabQueryDuoWorkflowWorkflowsFilterBuilder {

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

    private GitLabQueryDuoWorkflowWorkflowsFilterBuilder() {}

    public static GitLabQueryDuoWorkflowWorkflowsFilterBuilder builder() {
        return new GitLabQueryDuoWorkflowWorkflowsFilterBuilder();
    }

    public static GitLabQueryDuoWorkflowWorkflowsFilterBuilder builder(final GitLabQueryDuoWorkflowWorkflowsFilter from) {
        return new GitLabQueryDuoWorkflowWorkflowsFilterBuilder()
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

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder mergeRequestIid(final String mergeRequestIid) {
        this.mergeRequestIid = mergeRequestIid;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder excludeTypes(final List<String> excludeTypes) {
        this.excludeTypes = excludeTypes;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder excludeSourceTypes(final List<GitLabDuoWorkflowSourceType> excludeSourceTypes) {
        this.excludeSourceTypes = excludeSourceTypes;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder excludeCreatedInteractiveCliSessions(final Boolean excludeCreatedInteractiveCliSessions) {
        this.excludeCreatedInteractiveCliSessions = excludeCreatedInteractiveCliSessions;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder sort(final GitLabDuoWorkflowsWorkflowSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder environment(final GitLabWorkflowEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder statusGroup(final GitLabDuoWorkflowStatusGroup statusGroup) {
        this.statusGroup = statusGroup;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder statuses(final List<GitLabDuoWorkflowStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilterBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabQueryDuoWorkflowWorkflowsFilter build() {
        return new GitLabQueryDuoWorkflowWorkflowsFilter(projectPath, projectId, namespaceId, mergeRequestIid, type, excludeTypes, excludeSourceTypes, excludeCreatedInteractiveCliSessions, sort, environment, workflowId, ids, search, statusGroup, statuses, updatedAfter, workItemIid);
    }
}
