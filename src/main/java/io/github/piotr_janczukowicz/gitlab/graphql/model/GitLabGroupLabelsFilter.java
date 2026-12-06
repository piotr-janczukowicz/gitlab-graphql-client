package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupLabelsFilter(
        @Nullable String title,
        @Nullable String searchTerm,
        @Nullable Boolean fuzzySearch,
        @Nullable List<GitLabLabelSearchFieldList> searchIn,
        @Nullable Boolean includeAncestorGroups,
        @Nullable Boolean archived,
        @Nullable Boolean includeDescendantGroups,
        @Nullable Boolean onlyGroupLabels) {
    public GitLabGroupLabelsFilter {
        searchIn = ListUtils.copy(searchIn);
    }
}
