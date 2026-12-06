package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupDescendantGroupsFilter(
        @Nullable Boolean includeParentDescendants,
        @Nullable Boolean owned,
        @Nullable String search,
        @Nullable List<String> ids,
        @Nullable Boolean archived,
        @Nullable GitLabGroupSort sort) {
    public GitLabGroupDescendantGroupsFilter {
        ids = ListUtils.copy(ids);
    }
}
