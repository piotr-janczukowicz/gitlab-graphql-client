package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupContactsFilter(
        @Nullable GitLabContactSort sort,
        @Nullable String search,
        @Nullable GitLabCustomerRelationsContactState state,
        @Nullable List<String> ids) {
    public GitLabGroupContactsFilter {
        ids = ListUtils.copy(ids);
    }
}
