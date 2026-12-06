package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDuoCodeSuggestionsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable List<String> language,
        @Nullable List<String> languageNot,
        @Nullable List<String> ideName,
        @Nullable List<String> ideNameNot,
        @Nullable Instant timestampFrom,
        @Nullable Instant timestampTo) {
    public GitLabAnalyticsDuoCodeSuggestionsFilter {
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
        language = ListUtils.copy(language);
        languageNot = ListUtils.copy(languageNot);
        ideName = ListUtils.copy(ideName);
        ideNameNot = ListUtils.copy(ideNameNot);
    }
}
