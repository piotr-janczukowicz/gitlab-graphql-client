package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEpicIssueAlertManagementAlertsFilterBuilder {

    private String iid;
    private List<GitLabAlertManagementStatus> statuses;
    private GitLabAlertManagementAlertSort sort;
    private GitLabAlertManagementDomainFilter domain;
    private String search;
    private String assigneeUsername;

    private GitLabEpicIssueAlertManagementAlertsFilterBuilder() {}

    public static GitLabEpicIssueAlertManagementAlertsFilterBuilder builder() {
        return new GitLabEpicIssueAlertManagementAlertsFilterBuilder();
    }

    public static GitLabEpicIssueAlertManagementAlertsFilterBuilder builder(final GitLabEpicIssueAlertManagementAlertsFilter from) {
        return new GitLabEpicIssueAlertManagementAlertsFilterBuilder()
                .iid(from.iid())
                .statuses(from.statuses())
                .sort(from.sort())
                .domain(from.domain())
                .search(from.search())
                .assigneeUsername(from.assigneeUsername());
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder statuses(final List<GitLabAlertManagementStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder sort(final GitLabAlertManagementAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder domain(final GitLabAlertManagementDomainFilter domain) {
        this.domain = domain;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabEpicIssueAlertManagementAlertsFilter build() {
        return new GitLabEpicIssueAlertManagementAlertsFilter(iid, statuses, sort, domain, search, assigneeUsername);
    }
}
