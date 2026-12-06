package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAscpComponentsFilterBuilder {

    private String title;
    private String subDirectory;

    private GitLabProjectAscpComponentsFilterBuilder() {}

    public static GitLabProjectAscpComponentsFilterBuilder builder() {
        return new GitLabProjectAscpComponentsFilterBuilder();
    }

    public static GitLabProjectAscpComponentsFilterBuilder builder(final GitLabProjectAscpComponentsFilter from) {
        return new GitLabProjectAscpComponentsFilterBuilder()
                .title(from.title())
                .subDirectory(from.subDirectory());
    }

    public GitLabProjectAscpComponentsFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectAscpComponentsFilterBuilder subDirectory(final String subDirectory) {
        this.subDirectory = subDirectory;
        return this;
    }

    public GitLabProjectAscpComponentsFilter build() {
        return new GitLabProjectAscpComponentsFilter(title, subDirectory);
    }
}
