package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraServiceProjectsFilterBuilder {

    private String name;

    private GitLabJiraServiceProjectsFilterBuilder() {}

    public static GitLabJiraServiceProjectsFilterBuilder builder() {
        return new GitLabJiraServiceProjectsFilterBuilder();
    }

    public static GitLabJiraServiceProjectsFilterBuilder builder(final GitLabJiraServiceProjectsFilter from) {
        return new GitLabJiraServiceProjectsFilterBuilder()
                .name(from.name());
    }

    public GitLabJiraServiceProjectsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabJiraServiceProjectsFilter build() {
        return new GitLabJiraServiceProjectsFilter(name);
    }
}
