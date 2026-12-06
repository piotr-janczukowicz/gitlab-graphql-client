package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleExternalStatusCheckCreateInputBuilder {

    private String clientMutationId;
    private String branchRuleId;
    private String name;
    private String externalUrl;
    private String sharedSecret;

    private GitLabBranchRuleExternalStatusCheckCreateInputBuilder() {}

    public static GitLabBranchRuleExternalStatusCheckCreateInputBuilder builder() {
        return new GitLabBranchRuleExternalStatusCheckCreateInputBuilder();
    }

    public static GitLabBranchRuleExternalStatusCheckCreateInputBuilder builder(final GitLabBranchRuleExternalStatusCheckCreateInput from) {
        return new GitLabBranchRuleExternalStatusCheckCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .branchRuleId(from.branchRuleId())
                .name(from.name())
                .externalUrl(from.externalUrl())
                .sharedSecret(from.sharedSecret());
    }

    public GitLabBranchRuleExternalStatusCheckCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckCreateInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckCreateInputBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckCreateInputBuilder sharedSecret(final String sharedSecret) {
        this.sharedSecret = sharedSecret;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckCreateInput build() {
        return new GitLabBranchRuleExternalStatusCheckCreateInput(clientMutationId, branchRuleId, name, externalUrl, sharedSecret);
    }
}
