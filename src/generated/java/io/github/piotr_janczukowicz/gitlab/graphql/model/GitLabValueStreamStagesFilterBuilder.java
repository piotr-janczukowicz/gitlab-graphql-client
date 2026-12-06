package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabValueStreamStagesFilterBuilder {

    private String id;

    private GitLabValueStreamStagesFilterBuilder() {}

    public static GitLabValueStreamStagesFilterBuilder builder() {
        return new GitLabValueStreamStagesFilterBuilder();
    }

    public static GitLabValueStreamStagesFilterBuilder builder(final GitLabValueStreamStagesFilter from) {
        return new GitLabValueStreamStagesFilterBuilder()
                .id(from.id());
    }

    public GitLabValueStreamStagesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabValueStreamStagesFilter build() {
        return new GitLabValueStreamStagesFilter(id);
    }
}
