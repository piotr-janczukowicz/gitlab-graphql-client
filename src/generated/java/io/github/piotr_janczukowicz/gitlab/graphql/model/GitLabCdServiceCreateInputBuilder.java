package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdServiceCreateInputBuilder {

    private String clientMutationId;
    private String applicationId;
    private String name;
    private String description;

    private GitLabCdServiceCreateInputBuilder() {}

    public static GitLabCdServiceCreateInputBuilder builder() {
        return new GitLabCdServiceCreateInputBuilder();
    }

    public static GitLabCdServiceCreateInputBuilder builder(final GitLabCdServiceCreateInput from) {
        return new GitLabCdServiceCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .applicationId(from.applicationId())
                .name(from.name())
                .description(from.description());
    }

    public GitLabCdServiceCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdServiceCreateInputBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabCdServiceCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdServiceCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdServiceCreateInput build() {
        return new GitLabCdServiceCreateInput(clientMutationId, applicationId, name, description);
    }
}
