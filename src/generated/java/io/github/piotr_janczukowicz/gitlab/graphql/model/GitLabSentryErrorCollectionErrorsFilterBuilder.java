package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSentryErrorCollectionErrorsFilterBuilder {

    private String searchTerm;
    private String sort;

    private GitLabSentryErrorCollectionErrorsFilterBuilder() {}

    public static GitLabSentryErrorCollectionErrorsFilterBuilder builder() {
        return new GitLabSentryErrorCollectionErrorsFilterBuilder();
    }

    public static GitLabSentryErrorCollectionErrorsFilterBuilder builder(final GitLabSentryErrorCollectionErrorsFilter from) {
        return new GitLabSentryErrorCollectionErrorsFilterBuilder()
                .searchTerm(from.searchTerm())
                .sort(from.sort());
    }

    public GitLabSentryErrorCollectionErrorsFilterBuilder searchTerm(final String searchTerm) {
        this.searchTerm = searchTerm;
        return this;
    }

    public GitLabSentryErrorCollectionErrorsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabSentryErrorCollectionErrorsFilter build() {
        return new GitLabSentryErrorCollectionErrorsFilter(searchTerm, sort);
    }
}
