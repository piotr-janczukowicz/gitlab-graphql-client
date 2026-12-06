package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestUpdateApprovalRuleInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Integer approvalsRequired;
    private Integer approvalRuleId;
    private String name;
    private List<String> groupIds;
    private List<String> userIds;
    private Boolean removeHiddenGroups;

    private GitLabMergeRequestUpdateApprovalRuleInputBuilder() {}

    public static GitLabMergeRequestUpdateApprovalRuleInputBuilder builder() {
        return new GitLabMergeRequestUpdateApprovalRuleInputBuilder();
    }

    public static GitLabMergeRequestUpdateApprovalRuleInputBuilder builder(final GitLabMergeRequestUpdateApprovalRuleInput from) {
        return new GitLabMergeRequestUpdateApprovalRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .approvalsRequired(from.approvalsRequired())
                .approvalRuleId(from.approvalRuleId())
                .name(from.name())
                .groupIds(from.groupIds())
                .userIds(from.userIds())
                .removeHiddenGroups(from.removeHiddenGroups());
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder approvalRuleId(final Integer approvalRuleId) {
        this.approvalRuleId = approvalRuleId;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInputBuilder removeHiddenGroups(final Boolean removeHiddenGroups) {
        this.removeHiddenGroups = removeHiddenGroups;
        return this;
    }

    public GitLabMergeRequestUpdateApprovalRuleInput build() {
        return new GitLabMergeRequestUpdateApprovalRuleInput(clientMutationId, projectPath, iid, approvalsRequired, approvalRuleId, name, groupIds, userIds, removeHiddenGroups);
    }
}
