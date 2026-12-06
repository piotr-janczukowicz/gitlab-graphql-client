package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryStandardRolesFilterBuilder {

    private List<GitLabMemberAccessLevel> accessLevel;

    private GitLabQueryStandardRolesFilterBuilder() {}

    public static GitLabQueryStandardRolesFilterBuilder builder() {
        return new GitLabQueryStandardRolesFilterBuilder();
    }

    public static GitLabQueryStandardRolesFilterBuilder builder(final GitLabQueryStandardRolesFilter from) {
        return new GitLabQueryStandardRolesFilterBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabQueryStandardRolesFilterBuilder accessLevel(final List<GitLabMemberAccessLevel> accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabQueryStandardRolesFilter build() {
        return new GitLabQueryStandardRolesFilter(accessLevel);
    }
}
