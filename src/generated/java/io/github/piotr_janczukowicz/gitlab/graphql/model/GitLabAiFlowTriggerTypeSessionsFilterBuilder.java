package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAiFlowTriggerTypeSessionsFilterBuilder {

    private List<GitLabDuoWorkflowStatus> statuses;
    private String search;
    private Instant createdAfter;
    private Instant createdBefore;
    private GitLabDuoWorkflowsWorkflowSort sort;

    private GitLabAiFlowTriggerTypeSessionsFilterBuilder() {}

    public static GitLabAiFlowTriggerTypeSessionsFilterBuilder builder() {
        return new GitLabAiFlowTriggerTypeSessionsFilterBuilder();
    }

    public static GitLabAiFlowTriggerTypeSessionsFilterBuilder builder(final GitLabAiFlowTriggerTypeSessionsFilter from) {
        return new GitLabAiFlowTriggerTypeSessionsFilterBuilder()
                .statuses(from.statuses())
                .search(from.search())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .sort(from.sort());
    }

    public GitLabAiFlowTriggerTypeSessionsFilterBuilder statuses(final List<GitLabDuoWorkflowStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabAiFlowTriggerTypeSessionsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAiFlowTriggerTypeSessionsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabAiFlowTriggerTypeSessionsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabAiFlowTriggerTypeSessionsFilterBuilder sort(final GitLabDuoWorkflowsWorkflowSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAiFlowTriggerTypeSessionsFilter build() {
        return new GitLabAiFlowTriggerTypeSessionsFilter(statuses, search, createdAfter, createdBefore, sort);
    }
}
