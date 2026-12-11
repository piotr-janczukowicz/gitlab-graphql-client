package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupGroupMembersCountFilterBuilder {

    private Boolean excludeInvites;
    private Integer limit;

    private GitLabGroupGroupMembersCountFilterBuilder() {}

    public static GitLabGroupGroupMembersCountFilterBuilder builder() {
        return new GitLabGroupGroupMembersCountFilterBuilder();
    }

    public static GitLabGroupGroupMembersCountFilterBuilder builder(final GitLabGroupGroupMembersCountFilter from) {
        return new GitLabGroupGroupMembersCountFilterBuilder()
                .excludeInvites(from.excludeInvites())
                .limit(from.limit());
    }

    public GitLabGroupGroupMembersCountFilterBuilder excludeInvites(final Boolean excludeInvites) {
        this.excludeInvites = excludeInvites;
        return this;
    }

    public GitLabGroupGroupMembersCountFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabGroupGroupMembersCountFilter build() {
        return new GitLabGroupGroupMembersCountFilter(excludeInvites, limit);
    }
}
