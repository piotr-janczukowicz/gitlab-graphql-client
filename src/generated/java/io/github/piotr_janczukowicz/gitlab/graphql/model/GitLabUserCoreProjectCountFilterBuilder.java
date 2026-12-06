package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreProjectCountFilterBuilder {

    private String organizationId;

    private GitLabUserCoreProjectCountFilterBuilder() {}

    public static GitLabUserCoreProjectCountFilterBuilder builder() {
        return new GitLabUserCoreProjectCountFilterBuilder();
    }

    public static GitLabUserCoreProjectCountFilterBuilder builder(final GitLabUserCoreProjectCountFilter from) {
        return new GitLabUserCoreProjectCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabUserCoreProjectCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabUserCoreProjectCountFilter build() {
        return new GitLabUserCoreProjectCountFilter(organizationId);
    }
}
