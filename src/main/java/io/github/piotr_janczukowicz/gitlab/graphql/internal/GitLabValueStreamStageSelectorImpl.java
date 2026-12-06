package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNegatedValueStreamAnalyticsIssuableFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeframe;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamStageSelectorImpl implements GitLabValueStreamStageSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabValueStreamStageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean custom() {
        return cursor.requiredScalar("custom", LeafType.BOOLEAN);
    }

    @Override
    public String endEventHtmlDescription() {
        return cursor.requiredScalar("endEventHtmlDescription", LeafType.STRING);
    }

    @Override
    public GitLabValueStreamStageEvent endEventIdentifier() {
        return cursor.requiredScalar(
                "endEventIdentifier",
                LeafType.ofEnum(GitLabValueStreamStageEvent::of, GitLabValueStreamStageEvent.ISSUE_CREATED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R endEventLabel(final Function<GitLabLabelSelector, R> selection) {
        return cursor.object("endEventLabel", child -> selection.apply(new GitLabLabelSelectorImpl(child)));
    }

    @Override
    public boolean hidden() {
        return cursor.requiredScalar("hidden", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R metrics(
            final GitLabTimeframe timeframe,
            final GitLabValueStreamStageMetricsFilter filter,
            final Function<GitLabValueStreamStageMetricsSelector, R> selection) {
        requireNonNull(timeframe, "timeframe");
        requireNonNull(filter, "filter");
        return cursor.requiredObject(
                "metrics",
                child -> selection.apply(new GitLabValueStreamStageMetricsSelectorImpl(child)),
                Argument.of("timeframe", "Timeframe!", timeframe, GitLabTimeframe::toVariable),
                Argument.of("assigneeUsernames", "[String!]", filter.assigneeUsernames()),
                Argument.of("authorUsername", TYPE_STRING, filter.authorUsername()),
                Argument.of("milestoneTitle", TYPE_STRING, filter.milestoneTitle()),
                Argument.of("labelNames", "[String!]", filter.labelNames()),
                Argument.of("epicId", "ID", filter.epicId()),
                Argument.of("iterationId", "ID", filter.iterationId()),
                Argument.of("weight", "Int", filter.weight()),
                Argument.of("myReactionEmoji", TYPE_STRING, filter.myReactionEmoji()),
                Argument.of(
                        "not",
                        "NegatedValueStreamAnalyticsIssuableFilterInput",
                        filter.not(),
                        GitLabNegatedValueStreamAnalyticsIssuableFilterInput::toVariable),
                Argument.of("projectIds", "[ProjectID!]", filter.projectIds()));
    }

    @Override
    public <R extends @Nullable Object> R metrics(
            final GitLabTimeframe timeframe, final Function<GitLabValueStreamStageMetricsSelector, R> selection) {
        return metrics(
                timeframe, GitLabValueStreamStageMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String startEventHtmlDescription() {
        return cursor.requiredScalar("startEventHtmlDescription", LeafType.STRING);
    }

    @Override
    public GitLabValueStreamStageEvent startEventIdentifier() {
        return cursor.requiredScalar(
                "startEventIdentifier",
                LeafType.ofEnum(GitLabValueStreamStageEvent::of, GitLabValueStreamStageEvent.ISSUE_CREATED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R startEventLabel(final Function<GitLabLabelSelector, R> selection) {
        return cursor.object("startEventLabel", child -> selection.apply(new GitLabLabelSelectorImpl(child)));
    }
}
