package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabIssueSetEscalationPolicyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private OptionalNull<String> escalationPolicyId;

    private GitLabIssueSetEscalationPolicyInputBuilder() {}

    public static GitLabIssueSetEscalationPolicyInputBuilder builder() {
        return new GitLabIssueSetEscalationPolicyInputBuilder();
    }

    public static GitLabIssueSetEscalationPolicyInputBuilder builder(final GitLabIssueSetEscalationPolicyInput from) {
        return new GitLabIssueSetEscalationPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .escalationPolicyId(from.escalationPolicyId());
    }

    public GitLabIssueSetEscalationPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetEscalationPolicyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetEscalationPolicyInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetEscalationPolicyInputBuilder escalationPolicyId(final OptionalNull<String> escalationPolicyId) {
        this.escalationPolicyId = escalationPolicyId;
        return this;
    }

    public GitLabIssueSetEscalationPolicyInput build() {
        return new GitLabIssueSetEscalationPolicyInput(clientMutationId, projectPath, iid, escalationPolicyId);
    }
}
