package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryTopicsFilterBuilder {

    private String search;
    private String organizationId;

    private GitLabQueryTopicsFilterBuilder() {}

    public static GitLabQueryTopicsFilterBuilder builder() {
        return new GitLabQueryTopicsFilterBuilder();
    }

    public static GitLabQueryTopicsFilterBuilder builder(final GitLabQueryTopicsFilter from) {
        return new GitLabQueryTopicsFilterBuilder()
                .search(from.search())
                .organizationId(from.organizationId());
    }

    public GitLabQueryTopicsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryTopicsFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabQueryTopicsFilter build() {
        return new GitLabQueryTopicsFilter(search, organizationId);
    }
}
