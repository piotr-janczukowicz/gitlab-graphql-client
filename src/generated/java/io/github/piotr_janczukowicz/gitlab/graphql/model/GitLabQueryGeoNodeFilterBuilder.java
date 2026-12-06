package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryGeoNodeFilterBuilder {

    private String name;

    private GitLabQueryGeoNodeFilterBuilder() {}

    public static GitLabQueryGeoNodeFilterBuilder builder() {
        return new GitLabQueryGeoNodeFilterBuilder();
    }

    public static GitLabQueryGeoNodeFilterBuilder builder(final GitLabQueryGeoNodeFilter from) {
        return new GitLabQueryGeoNodeFilterBuilder()
                .name(from.name());
    }

    public GitLabQueryGeoNodeFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabQueryGeoNodeFilter build() {
        return new GitLabQueryGeoNodeFilter(name);
    }
}
