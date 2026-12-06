package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIssueAlertManagementAlertsFilterBuilder {

    private String iid;
    private List<GitLabAlertManagementStatus> statuses;
    private GitLabAlertManagementAlertSort sort;
    private GitLabAlertManagementDomainFilter domain;
    private String search;
    private String assigneeUsername;

    private GitLabIssueAlertManagementAlertsFilterBuilder() {}

    public static GitLabIssueAlertManagementAlertsFilterBuilder builder() {
        return new GitLabIssueAlertManagementAlertsFilterBuilder();
    }

    public static GitLabIssueAlertManagementAlertsFilterBuilder builder(final GitLabIssueAlertManagementAlertsFilter from) {
        return new GitLabIssueAlertManagementAlertsFilterBuilder()
                .iid(from.iid())
                .statuses(from.statuses())
                .sort(from.sort())
                .domain(from.domain())
                .search(from.search())
                .assigneeUsername(from.assigneeUsername());
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder statuses(final List<GitLabAlertManagementStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder sort(final GitLabAlertManagementAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder domain(final GitLabAlertManagementDomainFilter domain) {
        this.domain = domain;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabIssueAlertManagementAlertsFilter build() {
        return new GitLabIssueAlertManagementAlertsFilter(iid, statuses, sort, domain, search, assigneeUsername);
    }
}
