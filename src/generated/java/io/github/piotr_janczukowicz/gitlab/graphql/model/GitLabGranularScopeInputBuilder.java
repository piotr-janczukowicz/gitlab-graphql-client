package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGranularScopeInputBuilder {

    private List<String> permissions;
    private GitLabAccessTokenGranularScopeAccess access;
    private List<String> resourceIds;

    private GitLabGranularScopeInputBuilder() {}

    public static GitLabGranularScopeInputBuilder builder() {
        return new GitLabGranularScopeInputBuilder();
    }

    public static GitLabGranularScopeInputBuilder builder(final GitLabGranularScopeInput from) {
        return new GitLabGranularScopeInputBuilder()
                .permissions(from.permissions())
                .access(from.access())
                .resourceIds(from.resourceIds());
    }

    public GitLabGranularScopeInputBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabGranularScopeInputBuilder access(final GitLabAccessTokenGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabGranularScopeInputBuilder resourceIds(final List<String> resourceIds) {
        this.resourceIds = resourceIds;
        return this;
    }

    public GitLabGranularScopeInput build() {
        return new GitLabGranularScopeInput(permissions, access, resourceIds);
    }
}
