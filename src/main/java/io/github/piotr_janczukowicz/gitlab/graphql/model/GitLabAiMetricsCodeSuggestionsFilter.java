package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiMetricsCodeSuggestionsFilter(
        @Nullable List<String> ideNames, @Nullable List<String> languages) {
    public GitLabAiMetricsCodeSuggestionsFilter {
        ideNames = ListUtils.copy(ideNames);
        languages = ListUtils.copy(languages);
    }
}
