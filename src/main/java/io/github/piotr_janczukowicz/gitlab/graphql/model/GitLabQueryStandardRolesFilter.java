package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryStandardRolesFilter(@Nullable List<GitLabMemberAccessLevel> accessLevel) {
    public GitLabQueryStandardRolesFilter {
        accessLevel = ListUtils.copy(accessLevel);
    }
}
