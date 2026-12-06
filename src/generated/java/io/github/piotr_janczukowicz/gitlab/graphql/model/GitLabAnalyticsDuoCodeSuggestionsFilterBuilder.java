package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabAnalyticsDuoCodeSuggestionsFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;
    private List<String> userId;
    private List<String> userIdNot;
    private List<String> language;
    private List<String> languageNot;
    private List<String> ideName;
    private List<String> ideNameNot;
    private Instant timestampFrom;
    private Instant timestampTo;

    private GitLabAnalyticsDuoCodeSuggestionsFilterBuilder() {}

    public static GitLabAnalyticsDuoCodeSuggestionsFilterBuilder builder() {
        return new GitLabAnalyticsDuoCodeSuggestionsFilterBuilder();
    }

    public static GitLabAnalyticsDuoCodeSuggestionsFilterBuilder builder(final GitLabAnalyticsDuoCodeSuggestionsFilter from) {
        return new GitLabAnalyticsDuoCodeSuggestionsFilterBuilder()
                .descendantsScope(from.descendantsScope())
                .userId(from.userId())
                .userIdNot(from.userIdNot())
                .language(from.language())
                .languageNot(from.languageNot())
                .ideName(from.ideName())
                .ideNameNot(from.ideNameNot())
                .timestampFrom(from.timestampFrom())
                .timestampTo(from.timestampTo());
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder userIdNot(final List<String> userIdNot) {
        this.userIdNot = userIdNot;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder language(final List<String> language) {
        this.language = language;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder languageNot(final List<String> languageNot) {
        this.languageNot = languageNot;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder ideName(final List<String> ideName) {
        this.ideName = ideName;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder ideNameNot(final List<String> ideNameNot) {
        this.ideNameNot = ideNameNot;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder timestampFrom(final Instant timestampFrom) {
        this.timestampFrom = timestampFrom;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilterBuilder timestampTo(final Instant timestampTo) {
        this.timestampTo = timestampTo;
        return this;
    }

    public GitLabAnalyticsDuoCodeSuggestionsFilter build() {
        return new GitLabAnalyticsDuoCodeSuggestionsFilter(descendantsScope, userId, userIdNot, language, languageNot, ideName, ideNameNot, timestampFrom, timestampTo);
    }
}
