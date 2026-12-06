package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiMetricsCodeSuggestionsFilterBuilder {

    private List<String> ideNames;
    private List<String> languages;

    private GitLabAiMetricsCodeSuggestionsFilterBuilder() {}

    public static GitLabAiMetricsCodeSuggestionsFilterBuilder builder() {
        return new GitLabAiMetricsCodeSuggestionsFilterBuilder();
    }

    public static GitLabAiMetricsCodeSuggestionsFilterBuilder builder(final GitLabAiMetricsCodeSuggestionsFilter from) {
        return new GitLabAiMetricsCodeSuggestionsFilterBuilder()
                .ideNames(from.ideNames())
                .languages(from.languages());
    }

    public GitLabAiMetricsCodeSuggestionsFilterBuilder ideNames(final List<String> ideNames) {
        this.ideNames = ideNames;
        return this;
    }

    public GitLabAiMetricsCodeSuggestionsFilterBuilder languages(final List<String> languages) {
        this.languages = languages;
        return this;
    }

    public GitLabAiMetricsCodeSuggestionsFilter build() {
        return new GitLabAiMetricsCodeSuggestionsFilter(ideNames, languages);
    }
}
