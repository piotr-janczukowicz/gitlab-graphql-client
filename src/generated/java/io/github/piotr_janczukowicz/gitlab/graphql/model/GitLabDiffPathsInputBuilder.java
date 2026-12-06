package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffPathsInputBuilder {

    private String newPath;
    private String oldPath;

    private GitLabDiffPathsInputBuilder() {}

    public static GitLabDiffPathsInputBuilder builder() {
        return new GitLabDiffPathsInputBuilder();
    }

    public static GitLabDiffPathsInputBuilder builder(final GitLabDiffPathsInput from) {
        return new GitLabDiffPathsInputBuilder()
                .newPath(from.newPath())
                .oldPath(from.oldPath());
    }

    public GitLabDiffPathsInputBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabDiffPathsInputBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabDiffPathsInput build() {
        return new GitLabDiffPathsInput(newPath, oldPath);
    }
}
