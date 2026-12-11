package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiGovernanceMetricsSelector {

    <R extends @Nullable Object> @Nullable R agents(Function<GitLabAiGovernanceKpiSelector, R> selection);

    <R extends @Nullable Object> List<R> connectedAgents(
            GitLabAiGovernanceMetricsConnectedAgentsFilter filter,
            Function<GitLabAiGovernanceConnectedAgentSelector, R> selection);

    <R extends @Nullable Object> List<R> connectedAgents(
            Function<GitLabAiGovernanceConnectedAgentSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R sessionDistribution(
            Function<GitLabAiGovernanceSessionDistributionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sessions(Function<GitLabAiGovernanceKpiSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R toolCalls(Function<GitLabAiGovernanceKpiSelector, R> selection);

    <R extends @Nullable Object> List<R> topProjects(
            GitLabAiGovernanceMetricsTopProjectsFilter filter,
            Function<GitLabAiGovernanceProjectActivitySelector, R> selection);

    <R extends @Nullable Object> List<R> topProjects(Function<GitLabAiGovernanceProjectActivitySelector, R> selection);

    <R extends @Nullable Object> List<R> topUsers(
            GitLabAiGovernanceMetricsTopUsersFilter filter,
            Function<GitLabAiGovernanceUserActivitySelector, R> selection);

    <R extends @Nullable Object> List<R> topUsers(Function<GitLabAiGovernanceUserActivitySelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer violationsCount();
}
