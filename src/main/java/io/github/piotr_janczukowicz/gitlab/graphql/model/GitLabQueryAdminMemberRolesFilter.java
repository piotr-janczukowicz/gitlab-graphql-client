package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryAdminMemberRolesFilter(
        @Nullable Boolean assignable,
        @Nullable String id,
        @Nullable List<String> ids,
        @Nullable GitLabMemberRolesOrderBy orderBy,
        @Nullable GitLabSortDirectionEnum sort) {
    public GitLabQueryAdminMemberRolesFilter {
        ids = ListUtils.copy(ids);
    }
}
