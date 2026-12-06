package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleExternalStatusCheckUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String branchRuleId;
    private String name;
    private String externalUrl;
    private String sharedSecret;

    private GitLabBranchRuleExternalStatusCheckUpdateInputBuilder() {}

    public static GitLabBranchRuleExternalStatusCheckUpdateInputBuilder builder() {
        return new GitLabBranchRuleExternalStatusCheckUpdateInputBuilder();
    }

    public static GitLabBranchRuleExternalStatusCheckUpdateInputBuilder builder(final GitLabBranchRuleExternalStatusCheckUpdateInput from) {
        return new GitLabBranchRuleExternalStatusCheckUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .branchRuleId(from.branchRuleId())
                .name(from.name())
                .externalUrl(from.externalUrl())
                .sharedSecret(from.sharedSecret());
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInputBuilder sharedSecret(final String sharedSecret) {
        this.sharedSecret = sharedSecret;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckUpdateInput build() {
        return new GitLabBranchRuleExternalStatusCheckUpdateInput(clientMutationId, id, branchRuleId, name, externalUrl, sharedSecret);
    }
}
