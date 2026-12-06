package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder {

    private Integer addGroupId;
    private List<String> addUserEmails;
    private List<Integer> addUserIds;
    private Integer memberRoleId;

    private GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder() {}

    public static GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder builder() {
        return new GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder();
    }

    public static GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder builder(final GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter from) {
        return new GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder()
                .addGroupId(from.addGroupId())
                .addUserEmails(from.addUserEmails())
                .addUserIds(from.addUserIds())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addGroupId(final Integer addGroupId) {
        this.addGroupId = addGroupId;
        return this;
    }

    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addUserEmails(final List<String> addUserEmails) {
        this.addUserEmails = addUserEmails;
        return this;
    }

    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder addUserIds(final List<Integer> addUserIds) {
        this.addUserIds = addUserIds;
        return this;
    }

    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilterBuilder memberRoleId(final Integer memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter build() {
        return new GitLabProjectGitlabSubscriptionsPreviewBillableUserChangeFilter(addGroupId, addUserEmails, addUserIds, memberRoleId);
    }
}
