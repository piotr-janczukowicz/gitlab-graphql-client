package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryUserFilterBuilder {

    private String id;
    private String username;

    private GitLabQueryUserFilterBuilder() {}

    public static GitLabQueryUserFilterBuilder builder() {
        return new GitLabQueryUserFilterBuilder();
    }

    public static GitLabQueryUserFilterBuilder builder(final GitLabQueryUserFilter from) {
        return new GitLabQueryUserFilterBuilder()
                .id(from.id())
                .username(from.username());
    }

    public GitLabQueryUserFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryUserFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabQueryUserFilter build() {
        return new GitLabQueryUserFilter(id, username);
    }
}
