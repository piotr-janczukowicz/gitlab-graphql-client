package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAlertManagementAlertsFilterBuilder {

    private String iid;
    private List<GitLabAlertManagementStatus> statuses;
    private GitLabAlertManagementAlertSort sort;
    private GitLabAlertManagementDomainFilter domain;
    private String search;
    private String assigneeUsername;

    private GitLabProjectAlertManagementAlertsFilterBuilder() {}

    public static GitLabProjectAlertManagementAlertsFilterBuilder builder() {
        return new GitLabProjectAlertManagementAlertsFilterBuilder();
    }

    public static GitLabProjectAlertManagementAlertsFilterBuilder builder(final GitLabProjectAlertManagementAlertsFilter from) {
        return new GitLabProjectAlertManagementAlertsFilterBuilder()
                .iid(from.iid())
                .statuses(from.statuses())
                .sort(from.sort())
                .domain(from.domain())
                .search(from.search())
                .assigneeUsername(from.assigneeUsername());
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder statuses(final List<GitLabAlertManagementStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder sort(final GitLabAlertManagementAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder domain(final GitLabAlertManagementDomainFilter domain) {
        this.domain = domain;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectAlertManagementAlertsFilter build() {
        return new GitLabProjectAlertManagementAlertsFilter(iid, statuses, sort, domain, search, assigneeUsername);
    }
}
