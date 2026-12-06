package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestResyncSecurityPoliciesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;

    private GitLabMergeRequestResyncSecurityPoliciesInputBuilder() {}

    public static GitLabMergeRequestResyncSecurityPoliciesInputBuilder builder() {
        return new GitLabMergeRequestResyncSecurityPoliciesInputBuilder();
    }

    public static GitLabMergeRequestResyncSecurityPoliciesInputBuilder builder(final GitLabMergeRequestResyncSecurityPoliciesInput from) {
        return new GitLabMergeRequestResyncSecurityPoliciesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabMergeRequestResyncSecurityPoliciesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestResyncSecurityPoliciesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestResyncSecurityPoliciesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestResyncSecurityPoliciesInput build() {
        return new GitLabMergeRequestResyncSecurityPoliciesInput(clientMutationId, projectPath, iid);
    }
}
