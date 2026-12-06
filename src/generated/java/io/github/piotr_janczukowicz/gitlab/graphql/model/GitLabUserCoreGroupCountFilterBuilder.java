package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreGroupCountFilterBuilder {

    private String organizationId;

    private GitLabUserCoreGroupCountFilterBuilder() {}

    public static GitLabUserCoreGroupCountFilterBuilder builder() {
        return new GitLabUserCoreGroupCountFilterBuilder();
    }

    public static GitLabUserCoreGroupCountFilterBuilder builder(final GitLabUserCoreGroupCountFilter from) {
        return new GitLabUserCoreGroupCountFilterBuilder()
                .organizationId(from.organizationId());
    }

    public GitLabUserCoreGroupCountFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabUserCoreGroupCountFilter build() {
        return new GitLabUserCoreGroupCountFilter(organizationId);
    }
}
