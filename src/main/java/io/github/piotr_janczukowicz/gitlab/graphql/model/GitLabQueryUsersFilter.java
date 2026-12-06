package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabQueryUsersFilter(
        @Nullable List<String> ids,
        @Nullable List<String> usernames,
        @Nullable GitLabSort sort,
        @Nullable String search,
        @Nullable Boolean admins,
        @Nullable Boolean active,
        @Nullable Boolean humans,
        @Nullable String groupId,
        @Experimental @Nullable List<GitLabUserType> userTypes) {
    public GitLabQueryUsersFilter {
        ids = ListUtils.copy(ids);
        usernames = ListUtils.copy(usernames);
        userTypes = ListUtils.copy(userTypes);
    }
}
