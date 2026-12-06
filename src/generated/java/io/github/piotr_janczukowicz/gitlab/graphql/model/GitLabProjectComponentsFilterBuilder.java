package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComponentsFilterBuilder {

    private String name;

    private GitLabProjectComponentsFilterBuilder() {}

    public static GitLabProjectComponentsFilterBuilder builder() {
        return new GitLabProjectComponentsFilterBuilder();
    }

    public static GitLabProjectComponentsFilterBuilder builder(final GitLabProjectComponentsFilter from) {
        return new GitLabProjectComponentsFilterBuilder()
                .name(from.name());
    }

    public GitLabProjectComponentsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectComponentsFilter build() {
        return new GitLabProjectComponentsFilter(name);
    }
}
