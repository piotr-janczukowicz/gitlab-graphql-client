package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private Boolean enabled;
    private Integer ttl;

    private GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder() {}

    public static GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder builder() {
        return new GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder();
    }

    public static GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder builder(final GitLabUpdateDependencyProxyImageTtlGroupPolicyInput from) {
        return new GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .enabled(from.enabled())
                .ttl(from.ttl());
    }

    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInputBuilder ttl(final Integer ttl) {
        this.ttl = ttl;
        return this;
    }

    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInput build() {
        return new GitLabUpdateDependencyProxyImageTtlGroupPolicyInput(clientMutationId, groupPath, enabled, ttl);
    }
}
