package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenUpstreamDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMavenUpstreamDeleteInputBuilder() {}

    public static GitLabMavenUpstreamDeleteInputBuilder builder() {
        return new GitLabMavenUpstreamDeleteInputBuilder();
    }

    public static GitLabMavenUpstreamDeleteInputBuilder builder(final GitLabMavenUpstreamDeleteInput from) {
        return new GitLabMavenUpstreamDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMavenUpstreamDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenUpstreamDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenUpstreamDeleteInput build() {
        return new GitLabMavenUpstreamDeleteInput(clientMutationId, id);
    }
}
