package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdVersionCreateInputBuilder {

    private String clientMutationId;
    private String artifactSourceId;
    private String name;

    private GitLabCdVersionCreateInputBuilder() {}

    public static GitLabCdVersionCreateInputBuilder builder() {
        return new GitLabCdVersionCreateInputBuilder();
    }

    public static GitLabCdVersionCreateInputBuilder builder(final GitLabCdVersionCreateInput from) {
        return new GitLabCdVersionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .artifactSourceId(from.artifactSourceId())
                .name(from.name());
    }

    public GitLabCdVersionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdVersionCreateInputBuilder artifactSourceId(final String artifactSourceId) {
        this.artifactSourceId = artifactSourceId;
        return this;
    }

    public GitLabCdVersionCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdVersionCreateInput build() {
        return new GitLabCdVersionCreateInput(clientMutationId, artifactSourceId, name);
    }
}
