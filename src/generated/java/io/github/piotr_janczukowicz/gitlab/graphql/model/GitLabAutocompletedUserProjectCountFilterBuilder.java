package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserProjectCountFilterBuilder {

    private String organizationId;

    private GitLabAutocompletedUserProjectCountFilterBuilder() {}

    public static GitLabAutocompletedUserProjectCountFilterBuilder builder() {
        return new GitLabAutocompletedUserProjectCountFilterBuilder();
    }

    public static GitLabAutocompletedUserProjectCountFilterBuilder builder(final GitLabAutocompletedUserProjectCountFilter from) {
        return new GitLabAutocompletedUserProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabAutocompletedUserProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabAutocompletedUserProjectCountFilter build() {
        return new GitLabAutocompletedUserProjectCountFilter(organizationId);
    }
}
