package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWikiPagesFilterBuilder {

    private GitLabWikiPageSort sort;
    private GitLabWikiPageFilter filter;

    private GitLabProjectWikiPagesFilterBuilder() {}

    public static GitLabProjectWikiPagesFilterBuilder builder() {
        return new GitLabProjectWikiPagesFilterBuilder();
    }

    public static GitLabProjectWikiPagesFilterBuilder builder(final GitLabProjectWikiPagesFilter from) {
        return new GitLabProjectWikiPagesFilterBuilder()
                .sort(from.sort())
                .filter(from.filter());
    }

    public GitLabProjectWikiPagesFilterBuilder sort(final GitLabWikiPageSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectWikiPagesFilterBuilder filter(final GitLabWikiPageFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectWikiPagesFilter build() {
        return new GitLabProjectWikiPagesFilter(sort, filter);
    }
}
