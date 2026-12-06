package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiLintInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String content;
    private String ref;
    private Boolean dryRun;

    private GitLabCiLintInputBuilder() {}

    public static GitLabCiLintInputBuilder builder() {
        return new GitLabCiLintInputBuilder();
    }

    public static GitLabCiLintInputBuilder builder(final GitLabCiLintInput from) {
        return new GitLabCiLintInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .content(from.content())
                .ref(from.ref())
                .dryRun(from.dryRun());
    }

    public GitLabCiLintInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiLintInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiLintInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCiLintInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCiLintInputBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabCiLintInput build() {
        return new GitLabCiLintInput(clientMutationId, projectPath, content, ref, dryRun);
    }
}
