package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCreateSnippetInputBuilder {

    private String clientMutationId;
    private String title;
    private String description;
    private GitLabVisibilityLevelsEnum visibilityLevel;
    private String projectPath;
    private List<String> uploadedFiles;
    private List<GitLabSnippetBlobActionInputType> blobActions;

    private GitLabCreateSnippetInputBuilder() {}

    public static GitLabCreateSnippetInputBuilder builder() {
        return new GitLabCreateSnippetInputBuilder();
    }

    public static GitLabCreateSnippetInputBuilder builder(final GitLabCreateSnippetInput from) {
        return new GitLabCreateSnippetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .title(from.title())
                .description(from.description())
                .visibilityLevel(from.visibilityLevel())
                .projectPath(from.projectPath())
                .uploadedFiles(from.uploadedFiles())
                .blobActions(from.blobActions());
    }

    public GitLabCreateSnippetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateSnippetInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCreateSnippetInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCreateSnippetInputBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabCreateSnippetInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateSnippetInputBuilder uploadedFiles(final List<String> uploadedFiles) {
        this.uploadedFiles = uploadedFiles;
        return this;
    }

    public GitLabCreateSnippetInputBuilder blobActions(final List<GitLabSnippetBlobActionInputType> blobActions) {
        this.blobActions = blobActions;
        return this;
    }

    public GitLabCreateSnippetInput build() {
        return new GitLabCreateSnippetInput(clientMutationId, title, description, visibilityLevel, projectPath, uploadedFiles, blobActions);
    }
}
