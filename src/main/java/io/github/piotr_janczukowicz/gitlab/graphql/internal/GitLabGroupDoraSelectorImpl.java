package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkFilters;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricBucketingInterval;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupDoraSelectorImpl implements GitLabGroupDoraSelector {

    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_START_DATE = "startDate";
    private static final String PARAM_END_DATE = "endDate";

    private final Cursor cursor;

    GitLabGroupDoraSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> metrics(
            final GitLabGroupDoraMetricsFilter filter, final Function<GitLabDoraMetricSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "metrics",
                child -> selection.apply(new GitLabDoraMetricSelectorImpl(child)),
                Argument.of(PARAM_START_DATE, "Date", filter.startDate()),
                Argument.of(PARAM_END_DATE, "Date", filter.endDate()),
                Argument.of(
                        "interval",
                        "DoraMetricBucketingInterval",
                        filter.interval(),
                        GitLabDoraMetricBucketingInterval::value),
                Argument.of(
                        "environmentTiers",
                        "[DeploymentTier!]",
                        filter.environmentTiers(),
                        GitLabDeploymentTier::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> metrics(final Function<GitLabDoraMetricSelector, R> selection) {
        return metrics(GitLabGroupDoraMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final LocalDate startDate,
            final LocalDate endDate,
            final Paging paging,
            final GitLabGroupDoraProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(startDate, PARAM_START_DATE);
        requireNonNull(endDate, PARAM_END_DATE);
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("includeSubgroups", TYPE_BOOLEAN, filter.includeSubgroups()),
                Argument.of("includeSiblingProjects", TYPE_BOOLEAN, filter.includeSiblingProjects()),
                Argument.of("includeArchived", TYPE_BOOLEAN, filter.includeArchived()),
                Argument.of("notAimedForDeletion", TYPE_BOOLEAN, filter.notAimedForDeletion()),
                Argument.of("search", "String", filter.search()),
                Argument.of("sort", "NamespaceProjectSort", filter.sort(), GitLabNamespaceProjectSort::value),
                Argument.of("ids", "[ID!]", filter.ids()),
                Argument.of("withIssuesEnabled", TYPE_BOOLEAN, filter.withIssuesEnabled()),
                Argument.of("withMergeRequestsEnabled", TYPE_BOOLEAN, filter.withMergeRequestsEnabled()),
                Argument.of("withNamespaceDomainPages", TYPE_BOOLEAN, filter.withNamespaceDomainPages()),
                Argument.of("archivedOnly", TYPE_BOOLEAN, filter.archivedOnly()),
                Argument.of(
                        "complianceFrameworkFilters",
                        "ComplianceFrameworkFilters",
                        filter.complianceFrameworkFilters(),
                        GitLabComplianceFrameworkFilters::toVariable),
                Argument.of("hasCodeCoverage", TYPE_BOOLEAN, filter.hasCodeCoverage()),
                Argument.of("hasVulnerabilities", TYPE_BOOLEAN, filter.hasVulnerabilities()),
                Argument.of("sbomComponentId", "ID", filter.sbomComponentId()),
                Argument.of(PARAM_START_DATE, "Date!", startDate),
                Argument.of(PARAM_END_DATE, "Date!", endDate));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final LocalDate startDate,
            final LocalDate endDate,
            final Paging paging,
            final Function<GitLabProjectSelector, R> selection) {
        return projects(
                startDate,
                endDate,
                paging,
                GitLabGroupDoraProjectsFilterBuilder.builder().build(),
                selection);
    }
}
