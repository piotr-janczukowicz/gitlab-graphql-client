package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabWorkItemsCsvImportInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Upload file;

    private GitLabWorkItemsCsvImportInputBuilder() {}

    public static GitLabWorkItemsCsvImportInputBuilder builder() {
        return new GitLabWorkItemsCsvImportInputBuilder();
    }

    public static GitLabWorkItemsCsvImportInputBuilder builder(final GitLabWorkItemsCsvImportInput from) {
        return new GitLabWorkItemsCsvImportInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .file(from.file());
    }

    public GitLabWorkItemsCsvImportInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemsCsvImportInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabWorkItemsCsvImportInputBuilder file(final Upload file) {
        this.file = file;
        return this;
    }

    public GitLabWorkItemsCsvImportInput build() {
        return new GitLabWorkItemsCsvImportInput(clientMutationId, projectPath, file);
    }
}
