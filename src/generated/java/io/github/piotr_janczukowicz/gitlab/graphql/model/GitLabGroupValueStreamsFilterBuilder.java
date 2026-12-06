package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupValueStreamsFilterBuilder {

    private String id;

    private GitLabGroupValueStreamsFilterBuilder() {}

    public static GitLabGroupValueStreamsFilterBuilder builder() {
        return new GitLabGroupValueStreamsFilterBuilder();
    }

    public static GitLabGroupValueStreamsFilterBuilder builder(final GitLabGroupValueStreamsFilter from) {
        return new GitLabGroupValueStreamsFilterBuilder()
                .id(from.id());
    }

    public GitLabGroupValueStreamsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupValueStreamsFilter build() {
        return new GitLabGroupValueStreamsFilter(id);
    }
}
