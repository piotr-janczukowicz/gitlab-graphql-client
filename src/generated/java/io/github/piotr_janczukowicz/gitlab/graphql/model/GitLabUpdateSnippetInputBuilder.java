package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateSnippetInputBuilder {

    private String clientMutationId;
    private String id;
    private String title;
    private String description;
    private GitLabVisibilityLevelsEnum visibilityLevel;
    private List<GitLabSnippetBlobActionInputType> blobActions;

    private GitLabUpdateSnippetInputBuilder() {}

    public static GitLabUpdateSnippetInputBuilder builder() {
        return new GitLabUpdateSnippetInputBuilder();
    }

    public static GitLabUpdateSnippetInputBuilder builder(final GitLabUpdateSnippetInput from) {
        return new GitLabUpdateSnippetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .visibilityLevel(from.visibilityLevel())
                .blobActions(from.blobActions());
    }

    public GitLabUpdateSnippetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateSnippetInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateSnippetInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUpdateSnippetInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateSnippetInputBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabUpdateSnippetInputBuilder blobActions(final List<GitLabSnippetBlobActionInputType> blobActions) {
        this.blobActions = blobActions;
        return this;
    }

    public GitLabUpdateSnippetInput build() {
        return new GitLabUpdateSnippetInput(clientMutationId, id, title, description, visibilityLevel, blobActions);
    }
}
