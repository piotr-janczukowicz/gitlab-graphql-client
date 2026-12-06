package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAiFlowTriggersFilterBuilder {

    private List<String> ids;
    private GitLabAiFlowTriggerKind kind;
    private Boolean active;
    private GitLabAiFlowTriggerEventType eventType;
    private String search;
    private GitLabAiFlowTriggerLastRunStatus lastRunStatus;
    private GitLabAiFlowTriggerSort sort;

    private GitLabProjectAiFlowTriggersFilterBuilder() {}

    public static GitLabProjectAiFlowTriggersFilterBuilder builder() {
        return new GitLabProjectAiFlowTriggersFilterBuilder();
    }

    public static GitLabProjectAiFlowTriggersFilterBuilder builder(final GitLabProjectAiFlowTriggersFilter from) {
        return new GitLabProjectAiFlowTriggersFilterBuilder()
                .ids(from.ids())
                .kind(from.kind())
                .active(from.active())
                .eventType(from.eventType())
                .search(from.search())
                .lastRunStatus(from.lastRunStatus())
                .sort(from.sort());
    }

    public GitLabProjectAiFlowTriggersFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder kind(final GitLabAiFlowTriggerKind kind) {
        this.kind = kind;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder eventType(final GitLabAiFlowTriggerEventType eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder lastRunStatus(final GitLabAiFlowTriggerLastRunStatus lastRunStatus) {
        this.lastRunStatus = lastRunStatus;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilterBuilder sort(final GitLabAiFlowTriggerSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAiFlowTriggersFilter build() {
        return new GitLabProjectAiFlowTriggersFilter(ids, kind, active, eventType, search, lastRunStatus, sort);
    }
}
