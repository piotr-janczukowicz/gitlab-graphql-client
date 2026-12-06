package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallUserInputTypeBuilder {

    private String username;
    private GitLabDataVisualizationColorEnum colorPalette;
    private GitLabDataVisualizationWeightEnum colorWeight;

    private GitLabOncallUserInputTypeBuilder() {}

    public static GitLabOncallUserInputTypeBuilder builder() {
        return new GitLabOncallUserInputTypeBuilder();
    }

    public static GitLabOncallUserInputTypeBuilder builder(final GitLabOncallUserInputType from) {
        return new GitLabOncallUserInputTypeBuilder()
                .username(from.username())
                .colorPalette(from.colorPalette())
                .colorWeight(from.colorWeight());
    }

    public GitLabOncallUserInputTypeBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabOncallUserInputTypeBuilder colorPalette(final GitLabDataVisualizationColorEnum colorPalette) {
        this.colorPalette = colorPalette;
        return this;
    }

    public GitLabOncallUserInputTypeBuilder colorWeight(final GitLabDataVisualizationWeightEnum colorWeight) {
        this.colorWeight = colorWeight;
        return this;
    }

    public GitLabOncallUserInputType build() {
        return new GitLabOncallUserInputType(username, colorPalette, colorWeight);
    }
}
