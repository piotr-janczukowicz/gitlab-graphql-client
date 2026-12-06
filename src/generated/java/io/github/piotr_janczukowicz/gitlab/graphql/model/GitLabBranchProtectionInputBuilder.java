package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBranchProtectionInputBuilder {

    private List<GitLabMergeAccessLevelInput> mergeAccessLevels;
    private List<GitLabPushAccessLevelInput> pushAccessLevels;
    private Boolean allowForcePush;
    private Boolean codeOwnerApprovalRequired;

    private GitLabBranchProtectionInputBuilder() {}

    public static GitLabBranchProtectionInputBuilder builder() {
        return new GitLabBranchProtectionInputBuilder();
    }

    public static GitLabBranchProtectionInputBuilder builder(final GitLabBranchProtectionInput from) {
        return new GitLabBranchProtectionInputBuilder()
                .mergeAccessLevels(from.mergeAccessLevels())
                .pushAccessLevels(from.pushAccessLevels())
                .allowForcePush(from.allowForcePush())
                .codeOwnerApprovalRequired(from.codeOwnerApprovalRequired());
    }

    public GitLabBranchProtectionInputBuilder mergeAccessLevels(final List<GitLabMergeAccessLevelInput> mergeAccessLevels) {
        this.mergeAccessLevels = mergeAccessLevels;
        return this;
    }

    public GitLabBranchProtectionInputBuilder pushAccessLevels(final List<GitLabPushAccessLevelInput> pushAccessLevels) {
        this.pushAccessLevels = pushAccessLevels;
        return this;
    }

    public GitLabBranchProtectionInputBuilder allowForcePush(final Boolean allowForcePush) {
        this.allowForcePush = allowForcePush;
        return this;
    }

    public GitLabBranchProtectionInputBuilder codeOwnerApprovalRequired(final Boolean codeOwnerApprovalRequired) {
        this.codeOwnerApprovalRequired = codeOwnerApprovalRequired;
        return this;
    }

    public GitLabBranchProtectionInput build() {
        return new GitLabBranchProtectionInput(mergeAccessLevels, pushAccessLevels, allowForcePush, codeOwnerApprovalRequired);
    }
}
