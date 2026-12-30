package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyFirewallEnableInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabDependencyFirewallEnableInputBuilder() {}

    public static GitLabDependencyFirewallEnableInputBuilder builder() {
        return new GitLabDependencyFirewallEnableInputBuilder();
    }

    public static GitLabDependencyFirewallEnableInputBuilder builder(final GitLabDependencyFirewallEnableInput from) {
        return new GitLabDependencyFirewallEnableInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabDependencyFirewallEnableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDependencyFirewallEnableInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabDependencyFirewallEnableInput build() {
        return new GitLabDependencyFirewallEnableInput(clientMutationId, groupPath);
    }
}
