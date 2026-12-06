package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRequirementFilterBuilder {

    private GitLabSort sort;
    private GitLabRequirementState state;
    private String search;
    private List<String> authorUsername;
    private String iid;
    private List<String> iids;
    private String workItemIid;
    private List<String> workItemIids;
    private GitLabRequirementStatusFilter lastTestReportState;

    private GitLabProjectRequirementFilterBuilder() {}

    public static GitLabProjectRequirementFilterBuilder builder() {
        return new GitLabProjectRequirementFilterBuilder();
    }

    public static GitLabProjectRequirementFilterBuilder builder(final GitLabProjectRequirementFilter from) {
        return new GitLabProjectRequirementFilterBuilder()
                .sort(from.sort())
                .state(from.state())
                .search(from.search())
                .authorUsername(from.authorUsername())
                .iid(from.iid())
                .iids(from.iids())
                .workItemIid(from.workItemIid())
                .workItemIids(from.workItemIids())
                .lastTestReportState(from.lastTestReportState());
    }

    public GitLabProjectRequirementFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder state(final GitLabRequirementState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder workItemIids(final List<String> workItemIids) {
        this.workItemIids = workItemIids;
        return this;
    }

    public GitLabProjectRequirementFilterBuilder lastTestReportState(final GitLabRequirementStatusFilter lastTestReportState) {
        this.lastTestReportState = lastTestReportState;
        return this;
    }

    public GitLabProjectRequirementFilter build() {
        return new GitLabProjectRequirementFilter(sort, state, search, authorUsername, iid, iids, workItemIid, workItemIids, lastTestReportState);
    }
}
