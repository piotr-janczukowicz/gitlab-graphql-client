package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBranchRuleApprovalProjectRuleCreateInputBuilder {

    private String clientMutationId;
    private String branchRuleId;
    private String name;
    private Integer approvalsRequired;
    private List<String> userIds;
    private List<String> groupIds;
    private Double coverageMinimumThreshold;

    private GitLabBranchRuleApprovalProjectRuleCreateInputBuilder() {}

    public static GitLabBranchRuleApprovalProjectRuleCreateInputBuilder builder() {
        return new GitLabBranchRuleApprovalProjectRuleCreateInputBuilder();
    }

    public static GitLabBranchRuleApprovalProjectRuleCreateInputBuilder builder(final GitLabBranchRuleApprovalProjectRuleCreateInput from) {
        return new GitLabBranchRuleApprovalProjectRuleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .branchRuleId(from.branchRuleId())
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .userIds(from.userIds())
                .groupIds(from.groupIds())
                .coverageMinimumThreshold(from.coverageMinimumThreshold());
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInputBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabBranchRuleApprovalProjectRuleCreateInput build() {
        return new GitLabBranchRuleApprovalProjectRuleCreateInput(clientMutationId, branchRuleId, name, approvalsRequired, userIds, groupIds, coverageMinimumThreshold);
    }
}
