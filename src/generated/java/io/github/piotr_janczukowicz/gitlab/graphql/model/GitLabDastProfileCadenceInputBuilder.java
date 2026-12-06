package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDastProfileCadenceInputBuilder {

    private GitLabDastProfileCadenceUnit unit;
    private Integer duration;

    private GitLabDastProfileCadenceInputBuilder() {}

    public static GitLabDastProfileCadenceInputBuilder builder() {
        return new GitLabDastProfileCadenceInputBuilder();
    }

    public static GitLabDastProfileCadenceInputBuilder builder(final GitLabDastProfileCadenceInput from) {
        return new GitLabDastProfileCadenceInputBuilder()
                .unit(from.unit())
                .duration(from.duration());
    }

    public GitLabDastProfileCadenceInputBuilder unit(final GitLabDastProfileCadenceUnit unit) {
        this.unit = unit;
        return this;
    }

    public GitLabDastProfileCadenceInputBuilder duration(final Integer duration) {
        this.duration = duration;
        return this;
    }

    public GitLabDastProfileCadenceInput build() {
        return new GitLabDastProfileCadenceInput(unit, duration);
    }
}
