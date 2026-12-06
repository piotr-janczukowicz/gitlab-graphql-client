package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupStandardRoleFilter(@Nullable List<GitLabMemberAccessLevel> accessLevel) {
    public GitLabGroupStandardRoleFilter {
        accessLevel = ListUtils.copy(accessLevel);
    }
}
