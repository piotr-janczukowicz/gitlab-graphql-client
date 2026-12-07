package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder {

    private List<String> status;

    private GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder() {}

    public static GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder builder() {
        return new GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder();
    }

    public static GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder builder(final GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter from) {
        return new GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder()
                .status(from.status());
    }

    public GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder status(final List<String> status) {
        this.status = status;
        return this;
    }

    public GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter build() {
        return new GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilter(status);
    }
}
