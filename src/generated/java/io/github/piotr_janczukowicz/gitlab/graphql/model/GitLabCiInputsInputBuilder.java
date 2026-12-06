package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiInputsInputBuilder {

    private String name;
    private GitLabCiInputsValue value;
    private Boolean destroy;

    private GitLabCiInputsInputBuilder() {}

    public static GitLabCiInputsInputBuilder builder() {
        return new GitLabCiInputsInputBuilder();
    }

    public static GitLabCiInputsInputBuilder builder(final GitLabCiInputsInput from) {
        return new GitLabCiInputsInputBuilder()
                .name(from.name())
                .value(from.value())
                .destroy(from.destroy());
    }

    public GitLabCiInputsInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiInputsInputBuilder value(final GitLabCiInputsValue value) {
        this.value = value;
        return this;
    }

    public GitLabCiInputsInputBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabCiInputsInput build() {
        return new GitLabCiInputsInput(name, value, destroy);
    }
}
