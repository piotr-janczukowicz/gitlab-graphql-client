package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupStandardRoleFilterBuilder {

    private List<GitLabMemberAccessLevel> accessLevel;

    private GitLabGroupStandardRoleFilterBuilder() {}

    public static GitLabGroupStandardRoleFilterBuilder builder() {
        return new GitLabGroupStandardRoleFilterBuilder();
    }

    public static GitLabGroupStandardRoleFilterBuilder builder(final GitLabGroupStandardRoleFilter from) {
        return new GitLabGroupStandardRoleFilterBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupStandardRoleFilterBuilder accessLevel(final List<GitLabMemberAccessLevel> accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupStandardRoleFilter build() {
        return new GitLabGroupStandardRoleFilter(accessLevel);
    }
}
