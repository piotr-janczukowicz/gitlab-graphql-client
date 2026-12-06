package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupComponentsFilterBuilder {

    private String name;

    private GitLabGroupComponentsFilterBuilder() {}

    public static GitLabGroupComponentsFilterBuilder builder() {
        return new GitLabGroupComponentsFilterBuilder();
    }

    public static GitLabGroupComponentsFilterBuilder builder(final GitLabGroupComponentsFilter from) {
        return new GitLabGroupComponentsFilterBuilder()
                .name(from.name());
    }

    public GitLabGroupComponentsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupComponentsFilter build() {
        return new GitLabGroupComponentsFilter(name);
    }
}
