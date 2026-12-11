package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceConnectedAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsConnectedAgentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopUsersFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceMetricsTopUsersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceProjectActivitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceUserActivitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceMetricsSelectorImpl implements GitLabAiGovernanceMetricsSelector {

    private static final String TYPE_INT = "Int";
    private static final String PARAM_FILTER = "filter";
    private static final String LIMIT = "limit";

    private final Cursor cursor;

    GitLabAiGovernanceMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agents(final Function<GitLabAiGovernanceKpiSelector, R> selection) {
        return cursor.object("agents", child -> selection.apply(new GitLabAiGovernanceKpiSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> connectedAgents(
            final GitLabAiGovernanceMetricsConnectedAgentsFilter filter,
            final Function<GitLabAiGovernanceConnectedAgentSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "connectedAgents",
                child -> selection.apply(new GitLabAiGovernanceConnectedAgentSelectorImpl(child)),
                Argument.of(LIMIT, TYPE_INT, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> List<R> connectedAgents(
            final Function<GitLabAiGovernanceConnectedAgentSelector, R> selection) {
        return connectedAgents(
                GitLabAiGovernanceMetricsConnectedAgentsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sessionDistribution(
            final Function<GitLabAiGovernanceSessionDistributionSelector, R> selection) {
        return cursor.object(
                "sessionDistribution",
                child -> selection.apply(new GitLabAiGovernanceSessionDistributionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sessions(
            final Function<GitLabAiGovernanceKpiSelector, R> selection) {
        return cursor.object("sessions", child -> selection.apply(new GitLabAiGovernanceKpiSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R toolCalls(
            final Function<GitLabAiGovernanceKpiSelector, R> selection) {
        return cursor.object("toolCalls", child -> selection.apply(new GitLabAiGovernanceKpiSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> topProjects(
            final GitLabAiGovernanceMetricsTopProjectsFilter filter,
            final Function<GitLabAiGovernanceProjectActivitySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "topProjects",
                child -> selection.apply(new GitLabAiGovernanceProjectActivitySelectorImpl(child)),
                Argument.of(LIMIT, TYPE_INT, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> List<R> topProjects(
            final Function<GitLabAiGovernanceProjectActivitySelector, R> selection) {
        return topProjects(
                GitLabAiGovernanceMetricsTopProjectsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> topUsers(
            final GitLabAiGovernanceMetricsTopUsersFilter filter,
            final Function<GitLabAiGovernanceUserActivitySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "topUsers",
                child -> selection.apply(new GitLabAiGovernanceUserActivitySelectorImpl(child)),
                Argument.of(LIMIT, TYPE_INT, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> List<R> topUsers(
            final Function<GitLabAiGovernanceUserActivitySelector, R> selection) {
        return topUsers(GitLabAiGovernanceMetricsTopUsersFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer violationsCount() {
        return cursor.scalar("violationsCount", LeafType.INT);
    }
}
