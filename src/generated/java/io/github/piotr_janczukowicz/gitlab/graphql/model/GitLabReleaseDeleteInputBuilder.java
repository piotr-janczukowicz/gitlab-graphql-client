package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String tagName;

    private GitLabReleaseDeleteInputBuilder() {}

    public static GitLabReleaseDeleteInputBuilder builder() {
        return new GitLabReleaseDeleteInputBuilder();
    }

    public static GitLabReleaseDeleteInputBuilder builder(final GitLabReleaseDeleteInput from) {
        return new GitLabReleaseDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .tagName(from.tagName());
    }

    public GitLabReleaseDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabReleaseDeleteInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabReleaseDeleteInput build() {
        return new GitLabReleaseDeleteInput(clientMutationId, projectPath, tagName);
    }
}
