package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUploadDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private String secret;
    private String filename;

    private GitLabUploadDeleteInputBuilder() {}

    public static GitLabUploadDeleteInputBuilder builder() {
        return new GitLabUploadDeleteInputBuilder();
    }

    public static GitLabUploadDeleteInputBuilder builder(final GitLabUploadDeleteInput from) {
        return new GitLabUploadDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .secret(from.secret())
                .filename(from.filename());
    }

    public GitLabUploadDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUploadDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUploadDeleteInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUploadDeleteInputBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitLabUploadDeleteInputBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabUploadDeleteInput build() {
        return new GitLabUploadDeleteInput(clientMutationId, projectPath, groupPath, secret, filename);
    }
}
