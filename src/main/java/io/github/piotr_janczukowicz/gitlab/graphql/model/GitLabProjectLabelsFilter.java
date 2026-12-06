package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectLabelsFilter(
        @Nullable String title,
        @Nullable String searchTerm,
        @Nullable Boolean fuzzySearch,
        @Nullable List<GitLabLabelSearchFieldList> searchIn,
        @Nullable Boolean includeAncestorGroups,
        @Nullable Boolean archived) {
    public GitLabProjectLabelsFilter {
        searchIn = ListUtils.copy(searchIn);
    }
}
