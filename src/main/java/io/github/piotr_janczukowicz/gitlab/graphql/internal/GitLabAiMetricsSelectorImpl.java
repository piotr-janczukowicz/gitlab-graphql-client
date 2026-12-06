package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsNotInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsAgentPlatformFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsAgentPlatformFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsCodeSuggestionsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsCodeSuggestionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeReviewMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoChatMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMcpMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTroubleshootJobMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiMetricsSelectorImpl implements GitLabAiMetricsSelector {

    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";

    private final Cursor cursor;

    GitLabAiMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlatform(
            final GitLabAiMetricsAgentPlatformFilter filter,
            final Function<GitLabAgentPlatformMetricsSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "agentPlatform",
                child -> selection.apply(new GitLabAgentPlatformMetricsSelectorImpl(child)),
                Argument.of("flowTypes", TYPE_STRING_NON_NULL_LIST, filter.flowTypes()),
                Argument.of(
                        "not",
                        "AgentPlatformMetricsNotInput",
                        filter.not(),
                        GitLabAgentPlatformMetricsNotInput::toVariable));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPlatform(
            final Function<GitLabAgentPlatformMetricsSelector, R> selection) {
        return agentPlatform(GitLabAiMetricsAgentPlatformFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R chat(final Function<GitLabDuoChatMetricsSelector, R> selection) {
        return cursor.object("chat", child -> selection.apply(new GitLabDuoChatMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer codeContributorsCount() {
        return cursor.scalar("codeContributorsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeReview(
            final Function<GitLabCodeReviewMetricsSelector, R> selection) {
        return cursor.object("codeReview", child -> selection.apply(new GitLabCodeReviewMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeSuggestions(
            final GitLabAiMetricsCodeSuggestionsFilter filter,
            final Function<GitLabCodeSuggestionMetricsSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "codeSuggestions",
                child -> selection.apply(new GitLabCodeSuggestionMetricsSelectorImpl(child)),
                Argument.of("ideNames", TYPE_STRING_NON_NULL_LIST, filter.ideNames()),
                Argument.of("languages", TYPE_STRING_NON_NULL_LIST, filter.languages()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R codeSuggestions(
            final Function<GitLabCodeSuggestionMetricsSelector, R> selection) {
        return codeSuggestions(
                GitLabAiMetricsCodeSuggestionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer duoChatContributorsCount() {
        return cursor.scalar("duoChatContributorsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer duoUsedCount() {
        return cursor.scalar("duoUsedCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mcp(final Function<GitLabMcpMetricsSelector, R> selection) {
        return cursor.object("mcp", child -> selection.apply(new GitLabMcpMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer rootCauseAnalysisUsersCount() {
        return cursor.scalar("rootCauseAnalysisUsersCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R troubleshoot(
            final Function<GitLabTroubleshootJobMetricsSelector, R> selection) {
        return cursor.object(
                "troubleshoot", child -> selection.apply(new GitLabTroubleshootJobMetricsSelectorImpl(child)));
    }
}
