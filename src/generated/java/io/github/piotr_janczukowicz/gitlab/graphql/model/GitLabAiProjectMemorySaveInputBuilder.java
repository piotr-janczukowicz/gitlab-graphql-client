package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiProjectMemorySaveInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String summary;
    private String content;
    private List<String> replaces;

    private GitLabAiProjectMemorySaveInputBuilder() {}

    public static GitLabAiProjectMemorySaveInputBuilder builder() {
        return new GitLabAiProjectMemorySaveInputBuilder();
    }

    public static GitLabAiProjectMemorySaveInputBuilder builder(final GitLabAiProjectMemorySaveInput from) {
        return new GitLabAiProjectMemorySaveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .summary(from.summary())
                .content(from.content())
                .replaces(from.replaces());
    }

    public GitLabAiProjectMemorySaveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiProjectMemorySaveInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAiProjectMemorySaveInputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabAiProjectMemorySaveInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiProjectMemorySaveInputBuilder replaces(final List<String> replaces) {
        this.replaces = replaces;
        return this;
    }

    public GitLabAiProjectMemorySaveInput build() {
        return new GitLabAiProjectMemorySaveInput(clientMutationId, projectPath, summary, content, replaces);
    }
}
