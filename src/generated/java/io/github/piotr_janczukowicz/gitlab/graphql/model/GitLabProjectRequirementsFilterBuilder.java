package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRequirementsFilterBuilder {

    private GitLabSort sort;
    private GitLabRequirementState state;
    private String search;
    private List<String> authorUsername;
    private String iid;
    private List<String> iids;
    private String workItemIid;
    private List<String> workItemIids;
    private GitLabRequirementStatusFilter lastTestReportState;

    private GitLabProjectRequirementsFilterBuilder() {}

    public static GitLabProjectRequirementsFilterBuilder builder() {
        return new GitLabProjectRequirementsFilterBuilder();
    }

    public static GitLabProjectRequirementsFilterBuilder builder(final GitLabProjectRequirementsFilter from) {
        return new GitLabProjectRequirementsFilterBuilder()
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

    public GitLabProjectRequirementsFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder state(final GitLabRequirementState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder authorUsername(final List<String> authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder workItemIids(final List<String> workItemIids) {
        this.workItemIids = workItemIids;
        return this;
    }

    public GitLabProjectRequirementsFilterBuilder lastTestReportState(final GitLabRequirementStatusFilter lastTestReportState) {
        this.lastTestReportState = lastTestReportState;
        return this;
    }

    public GitLabProjectRequirementsFilter build() {
        return new GitLabProjectRequirementsFilter(sort, state, search, authorUsername, iid, iids, workItemIid, workItemIids, lastTestReportState);
    }
}
