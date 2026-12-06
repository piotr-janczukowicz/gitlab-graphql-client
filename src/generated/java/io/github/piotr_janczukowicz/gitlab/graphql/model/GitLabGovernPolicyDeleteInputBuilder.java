package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGovernPolicyDeleteInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String groupPath;
    private Integer id;

    private GitLabGovernPolicyDeleteInputBuilder() {}

    public static GitLabGovernPolicyDeleteInputBuilder builder() {
        return new GitLabGovernPolicyDeleteInputBuilder();
    }

    public static GitLabGovernPolicyDeleteInputBuilder builder(final GitLabGovernPolicyDeleteInput from) {
        return new GitLabGovernPolicyDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .groupPath(from.groupPath())
                .id(from.id());
    }

    public GitLabGovernPolicyDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGovernPolicyDeleteInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGovernPolicyDeleteInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabGovernPolicyDeleteInputBuilder id(final Integer id) {
        this.id = id;
        return this;
    }

    public GitLabGovernPolicyDeleteInput build() {
        return new GitLabGovernPolicyDeleteInput(clientMutationId, organizationId, groupPath, id);
    }
}
