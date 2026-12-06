package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectTextReplaceInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private List<String> replacements;

    private GitLabProjectTextReplaceInputBuilder() {}

    public static GitLabProjectTextReplaceInputBuilder builder() {
        return new GitLabProjectTextReplaceInputBuilder();
    }

    public static GitLabProjectTextReplaceInputBuilder builder(final GitLabProjectTextReplaceInput from) {
        return new GitLabProjectTextReplaceInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .replacements(from.replacements());
    }

    public GitLabProjectTextReplaceInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectTextReplaceInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectTextReplaceInputBuilder replacements(final List<String> replacements) {
        this.replacements = replacements;
        return this;
    }

    public GitLabProjectTextReplaceInput build() {
        return new GitLabProjectTextReplaceInput(clientMutationId, projectPath, replacements);
    }
}
