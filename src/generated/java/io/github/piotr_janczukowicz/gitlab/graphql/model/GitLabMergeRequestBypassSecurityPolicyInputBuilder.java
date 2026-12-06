package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestBypassSecurityPolicyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> securityPolicyIds;
    private String reason;

    private GitLabMergeRequestBypassSecurityPolicyInputBuilder() {}

    public static GitLabMergeRequestBypassSecurityPolicyInputBuilder builder() {
        return new GitLabMergeRequestBypassSecurityPolicyInputBuilder();
    }

    public static GitLabMergeRequestBypassSecurityPolicyInputBuilder builder(final GitLabMergeRequestBypassSecurityPolicyInput from) {
        return new GitLabMergeRequestBypassSecurityPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .securityPolicyIds(from.securityPolicyIds())
                .reason(from.reason());
    }

    public GitLabMergeRequestBypassSecurityPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestBypassSecurityPolicyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestBypassSecurityPolicyInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestBypassSecurityPolicyInputBuilder securityPolicyIds(final List<String> securityPolicyIds) {
        this.securityPolicyIds = securityPolicyIds;
        return this;
    }

    public GitLabMergeRequestBypassSecurityPolicyInputBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabMergeRequestBypassSecurityPolicyInput build() {
        return new GitLabMergeRequestBypassSecurityPolicyInput(clientMutationId, projectPath, iid, securityPolicyIds, reason);
    }
}
