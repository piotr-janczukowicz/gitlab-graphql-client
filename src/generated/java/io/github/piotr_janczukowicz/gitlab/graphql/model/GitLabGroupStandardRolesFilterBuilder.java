package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupStandardRolesFilterBuilder {

    private List<GitLabMemberAccessLevel> accessLevel;

    private GitLabGroupStandardRolesFilterBuilder() {}

    public static GitLabGroupStandardRolesFilterBuilder builder() {
        return new GitLabGroupStandardRolesFilterBuilder();
    }

    public static GitLabGroupStandardRolesFilterBuilder builder(final GitLabGroupStandardRolesFilter from) {
        return new GitLabGroupStandardRolesFilterBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupStandardRolesFilterBuilder accessLevel(final List<GitLabMemberAccessLevel> accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupStandardRolesFilter build() {
        return new GitLabGroupStandardRolesFilter(accessLevel);
    }
}
