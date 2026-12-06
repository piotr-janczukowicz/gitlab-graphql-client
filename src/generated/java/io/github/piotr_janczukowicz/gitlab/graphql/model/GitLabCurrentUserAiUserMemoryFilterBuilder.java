package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserAiUserMemoryFilterBuilder {

    private String namespaceId;
    private String organizationId;

    private GitLabCurrentUserAiUserMemoryFilterBuilder() {}

    public static GitLabCurrentUserAiUserMemoryFilterBuilder builder() {
        return new GitLabCurrentUserAiUserMemoryFilterBuilder();
    }

    public static GitLabCurrentUserAiUserMemoryFilterBuilder builder(final GitLabCurrentUserAiUserMemoryFilter from) {
        return new GitLabCurrentUserAiUserMemoryFilterBuilder()
                .namespaceId(from.namespaceId())
                .organizationId(from.organizationId());
    }

    public GitLabCurrentUserAiUserMemoryFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabCurrentUserAiUserMemoryFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCurrentUserAiUserMemoryFilter build() {
        return new GitLabCurrentUserAiUserMemoryFilter(namespaceId, organizationId);
    }
}
