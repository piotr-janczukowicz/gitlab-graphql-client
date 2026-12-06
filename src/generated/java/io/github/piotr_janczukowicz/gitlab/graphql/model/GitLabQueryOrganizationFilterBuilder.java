package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryOrganizationFilterBuilder {

    private String id;

    private GitLabQueryOrganizationFilterBuilder() {}

    public static GitLabQueryOrganizationFilterBuilder builder() {
        return new GitLabQueryOrganizationFilterBuilder();
    }

    public static GitLabQueryOrganizationFilterBuilder builder(final GitLabQueryOrganizationFilter from) {
        return new GitLabQueryOrganizationFilterBuilder()
                .id(from.id());
    }

    public GitLabQueryOrganizationFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryOrganizationFilter build() {
        return new GitLabQueryOrganizationFilter(id);
    }
}
