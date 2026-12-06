package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTrackedContextInputBuilder {

    private String name;
    private GitLabProjectTrackedContext type;

    private GitLabProjectTrackedContextInputBuilder() {}

    public static GitLabProjectTrackedContextInputBuilder builder() {
        return new GitLabProjectTrackedContextInputBuilder();
    }

    public static GitLabProjectTrackedContextInputBuilder builder(final GitLabProjectTrackedContextInput from) {
        return new GitLabProjectTrackedContextInputBuilder()
                .name(from.name())
                .type(from.type());
    }

    public GitLabProjectTrackedContextInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectTrackedContextInputBuilder type(final GitLabProjectTrackedContext type) {
        this.type = type;
        return this;
    }

    public GitLabProjectTrackedContextInput build() {
        return new GitLabProjectTrackedContextInput(name, type);
    }
}
