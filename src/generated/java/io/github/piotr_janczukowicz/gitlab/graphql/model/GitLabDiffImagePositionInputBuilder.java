package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffImagePositionInputBuilder {

    private String baseSha;
    private String headSha;
    private String startSha;
    private GitLabDiffPathsInput paths;
    private Integer height;
    private Integer width;
    private Integer x;
    private Integer y;

    private GitLabDiffImagePositionInputBuilder() {}

    public static GitLabDiffImagePositionInputBuilder builder() {
        return new GitLabDiffImagePositionInputBuilder();
    }

    public static GitLabDiffImagePositionInputBuilder builder(final GitLabDiffImagePositionInput from) {
        return new GitLabDiffImagePositionInputBuilder()
                .baseSha(from.baseSha())
                .headSha(from.headSha())
                .startSha(from.startSha())
                .paths(from.paths())
                .height(from.height())
                .width(from.width())
                .x(from.x())
                .y(from.y());
    }

    public GitLabDiffImagePositionInputBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder paths(final GitLabDiffPathsInput paths) {
        this.paths = paths;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabDiffImagePositionInputBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabDiffImagePositionInput build() {
        return new GitLabDiffImagePositionInput(baseSha, headSha, startSha, paths, height, width, x, y);
    }
}
