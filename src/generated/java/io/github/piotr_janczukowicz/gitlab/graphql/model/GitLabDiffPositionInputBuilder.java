package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffPositionInputBuilder {

    private String baseSha;
    private String headSha;
    private String startSha;
    private GitLabDiffPathsInput paths;
    private Integer newLine;
    private Integer oldLine;

    private GitLabDiffPositionInputBuilder() {}

    public static GitLabDiffPositionInputBuilder builder() {
        return new GitLabDiffPositionInputBuilder();
    }

    public static GitLabDiffPositionInputBuilder builder(final GitLabDiffPositionInput from) {
        return new GitLabDiffPositionInputBuilder()
                .baseSha(from.baseSha())
                .headSha(from.headSha())
                .startSha(from.startSha())
                .paths(from.paths())
                .newLine(from.newLine())
                .oldLine(from.oldLine());
    }

    public GitLabDiffPositionInputBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabDiffPositionInputBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabDiffPositionInputBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabDiffPositionInputBuilder paths(final GitLabDiffPathsInput paths) {
        this.paths = paths;
        return this;
    }

    public GitLabDiffPositionInputBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabDiffPositionInputBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabDiffPositionInput build() {
        return new GitLabDiffPositionInput(baseSha, headSha, startSha, paths, newLine, oldLine);
    }
}
