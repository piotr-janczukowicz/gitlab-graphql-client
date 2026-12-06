package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDiffImagePositionInputBuilder {

    private Integer x;
    private Integer y;
    private Integer width;
    private Integer height;

    private GitLabUpdateDiffImagePositionInputBuilder() {}

    public static GitLabUpdateDiffImagePositionInputBuilder builder() {
        return new GitLabUpdateDiffImagePositionInputBuilder();
    }

    public static GitLabUpdateDiffImagePositionInputBuilder builder(final GitLabUpdateDiffImagePositionInput from) {
        return new GitLabUpdateDiffImagePositionInputBuilder()
                .x(from.x())
                .y(from.y())
                .width(from.width())
                .height(from.height());
    }

    public GitLabUpdateDiffImagePositionInputBuilder x(final Integer x) {
        this.x = x;
        return this;
    }

    public GitLabUpdateDiffImagePositionInputBuilder y(final Integer y) {
        this.y = y;
        return this;
    }

    public GitLabUpdateDiffImagePositionInputBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitLabUpdateDiffImagePositionInputBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitLabUpdateDiffImagePositionInput build() {
        return new GitLabUpdateDiffImagePositionInput(x, y, width, height);
    }
}
