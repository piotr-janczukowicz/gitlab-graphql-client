package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryStandardRoleFilterBuilder {

    private List<GitLabMemberAccessLevel> accessLevel;

    private GitLabQueryStandardRoleFilterBuilder() {}

    public static GitLabQueryStandardRoleFilterBuilder builder() {
        return new GitLabQueryStandardRoleFilterBuilder();
    }

    public static GitLabQueryStandardRoleFilterBuilder builder(final GitLabQueryStandardRoleFilter from) {
        return new GitLabQueryStandardRoleFilterBuilder()
                .accessLevel(from.accessLevel());
    }

    public GitLabQueryStandardRoleFilterBuilder accessLevel(final List<GitLabMemberAccessLevel> accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabQueryStandardRoleFilter build() {
        return new GitLabQueryStandardRoleFilter(accessLevel);
    }
}
