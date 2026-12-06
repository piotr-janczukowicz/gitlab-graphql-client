package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserProjectCountFilterBuilder {

    private String organizationId;

    private GitLabCurrentUserProjectCountFilterBuilder() {}

    public static GitLabCurrentUserProjectCountFilterBuilder builder() {
        return new GitLabCurrentUserProjectCountFilterBuilder();
    }

    public static GitLabCurrentUserProjectCountFilterBuilder builder(final GitLabCurrentUserProjectCountFilter from) {
        return new GitLabCurrentUserProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabCurrentUserProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCurrentUserProjectCountFilter build() {
        return new GitLabCurrentUserProjectCountFilter(organizationId);
    }
}
