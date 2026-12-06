package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder {

    private Integer addGroupId;
    private List<String> addUserEmails;
    private List<Integer> addUserIds;
    private Integer memberRoleId;

    private GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder() {}

    public static GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder builder() {
        return new GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder();
    }

    public static GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder builder(final GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter from) {
        return new GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder()
                .addGroupId(from.addGroupId())
                .addUserEmails(from.addUserEmails())
                .addUserIds(from.addUserIds())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addGroupId(final Integer addGroupId) {
        this.addGroupId = addGroupId;
        return this;
    }

    public GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addUserEmails(final List<String> addUserEmails) {
        this.addUserEmails = addUserEmails;
        return this;
    }

    public GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addUserIds(final List<Integer> addUserIds) {
        this.addUserIds = addUserIds;
        return this;
    }

    public GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder memberRoleId(final Integer memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter build() {
        return new GitLabGroupGitlabSubscriptionsPreviewBillableUserChangeFilter(addGroupId, addUserEmails, addUserIds, memberRoleId);
    }
}
