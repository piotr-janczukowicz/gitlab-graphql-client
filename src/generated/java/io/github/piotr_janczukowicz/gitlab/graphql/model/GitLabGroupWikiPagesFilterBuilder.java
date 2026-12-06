package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWikiPagesFilterBuilder {

    private GitLabWikiPageSort sort;
    private GitLabWikiPageFilter filter;

    private GitLabGroupWikiPagesFilterBuilder() {}

    public static GitLabGroupWikiPagesFilterBuilder builder() {
        return new GitLabGroupWikiPagesFilterBuilder();
    }

    public static GitLabGroupWikiPagesFilterBuilder builder(final GitLabGroupWikiPagesFilter from) {
        return new GitLabGroupWikiPagesFilterBuilder()
                .sort(from.sort())
                .filter(from.filter());
    }

    public GitLabGroupWikiPagesFilterBuilder sort(final GitLabWikiPageSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupWikiPagesFilterBuilder filter(final GitLabWikiPageFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabGroupWikiPagesFilter build() {
        return new GitLabGroupWikiPagesFilter(sort, filter);
    }
}
