package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectValueStreamsFilterBuilder {

    private String id;

    private GitLabProjectValueStreamsFilterBuilder() {}

    public static GitLabProjectValueStreamsFilterBuilder builder() {
        return new GitLabProjectValueStreamsFilterBuilder();
    }

    public static GitLabProjectValueStreamsFilterBuilder builder(final GitLabProjectValueStreamsFilter from) {
        return new GitLabProjectValueStreamsFilterBuilder()
                .id(from.id());
    }

    public GitLabProjectValueStreamsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectValueStreamsFilter build() {
        return new GitLabProjectValueStreamsFilter(id);
    }
}
