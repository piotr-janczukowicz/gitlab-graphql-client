package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAlertManagementAlertFilterBuilder {

    private String iid;
    private List<GitLabAlertManagementStatus> statuses;
    private GitLabAlertManagementAlertSort sort;
    private GitLabAlertManagementDomainFilter domain;
    private String search;
    private String assigneeUsername;

    private GitLabProjectAlertManagementAlertFilterBuilder() {}

    public static GitLabProjectAlertManagementAlertFilterBuilder builder() {
        return new GitLabProjectAlertManagementAlertFilterBuilder();
    }

    public static GitLabProjectAlertManagementAlertFilterBuilder builder(final GitLabProjectAlertManagementAlertFilter from) {
        return new GitLabProjectAlertManagementAlertFilterBuilder()
                .iid(from.iid())
                .statuses(from.statuses())
                .sort(from.sort())
                .domain(from.domain())
                .search(from.search())
                .assigneeUsername(from.assigneeUsername());
    }

    public GitLabProjectAlertManagementAlertFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilterBuilder statuses(final List<GitLabAlertManagementStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilterBuilder sort(final GitLabAlertManagementAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilterBuilder domain(final GitLabAlertManagementDomainFilter domain) {
        this.domain = domain;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilterBuilder assigneeUsername(final String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectAlertManagementAlertFilter build() {
        return new GitLabProjectAlertManagementAlertFilter(iid, statuses, sort, domain, search, assigneeUsername);
    }
}
