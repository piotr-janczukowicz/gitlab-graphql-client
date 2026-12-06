package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabInstanceSecurityDashboardSelector {

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging,
            GitLabInstanceSecurityDashboardClusterAgentsFilter filter,
            Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> clusterAgents(
            Paging paging, Function<GitLabClusterAgentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging,
            GitLabInstanceSecurityDashboardProjectsFilter filter,
            Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> List<R> vulnerabilityGrades(
            GitLabInstanceSecurityDashboardVulnerabilityGradesFilter filter,
            Function<GitLabVulnerableProjectsByGradeSelector, R> selection);

    <R extends @Nullable Object> List<R> vulnerabilityGrades(
            Function<GitLabVulnerableProjectsByGradeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilityScanners(
            Paging paging, Function<GitLabVulnerabilityScannerSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilter filter,
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);

    <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection);
}
