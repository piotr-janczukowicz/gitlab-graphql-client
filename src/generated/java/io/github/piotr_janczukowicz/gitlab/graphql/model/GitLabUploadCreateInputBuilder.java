package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabUploadCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String groupPath;
    private Upload file;

    private GitLabUploadCreateInputBuilder() {}

    public static GitLabUploadCreateInputBuilder builder() {
        return new GitLabUploadCreateInputBuilder();
    }

    public static GitLabUploadCreateInputBuilder builder(final GitLabUploadCreateInput from) {
        return new GitLabUploadCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .groupPath(from.groupPath())
                .file(from.file());
    }

    public GitLabUploadCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUploadCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUploadCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabUploadCreateInputBuilder file(final Upload file) {
        this.file = file;
        return this;
    }

    public GitLabUploadCreateInput build() {
        return new GitLabUploadCreateInput(clientMutationId, projectPath, groupPath, file);
    }
}
