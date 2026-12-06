package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOncallRotationLengthInputTypeBuilder {

    private Integer length;
    private GitLabOncallRotationUnitEnum unit;

    private GitLabOncallRotationLengthInputTypeBuilder() {}

    public static GitLabOncallRotationLengthInputTypeBuilder builder() {
        return new GitLabOncallRotationLengthInputTypeBuilder();
    }

    public static GitLabOncallRotationLengthInputTypeBuilder builder(final GitLabOncallRotationLengthInputType from) {
        return new GitLabOncallRotationLengthInputTypeBuilder()
                .length(from.length())
                .unit(from.unit());
    }

    public GitLabOncallRotationLengthInputTypeBuilder length(final Integer length) {
        this.length = length;
        return this;
    }

    public GitLabOncallRotationLengthInputTypeBuilder unit(final GitLabOncallRotationUnitEnum unit) {
        this.unit = unit;
        return this;
    }

    public GitLabOncallRotationLengthInputType build() {
        return new GitLabOncallRotationLengthInputType(length, unit);
    }
}
