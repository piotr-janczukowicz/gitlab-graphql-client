package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBucketSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsMttrOverTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsMttrOverTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsRiskScoreFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsRiskScoreFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByAgeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesOverTimeFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByAgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesOverTimeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesPerSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesResolvedBySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionFunnelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityMetricsSelectorImpl implements GitLabSecurityMetricsSelector {

    private static final String TYPE_ISO_8601_DATE_NON_NULL = "ISO8601Date!";
    private static final String TYPE_VULNERABILITY_SEVERITY_NON_NULL_LIST = "[VulnerabilitySeverity!]";
    private static final String PARAM_START_DATE = "startDate";
    private static final String PARAM_END_DATE = "endDate";
    private static final String PARAM_FILTER = "filter";
    private static final String SEVERITY = "severity";

    private final Cursor cursor;

    GitLabSecurityMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> mttrOverTime(
            final LocalDate startDate,
            final LocalDate endDate,
            final GitLabSecurityMetricsMttrOverTimeFilter filter,
            final Function<GitLabMttrOverTimeBucketSelector, R> selection) {
        requireNonNull(startDate, PARAM_START_DATE);
        requireNonNull(endDate, PARAM_END_DATE);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "mttrOverTime",
                child -> selection.apply(new GitLabMttrOverTimeBucketSelectorImpl(child)),
                Argument.of(PARAM_START_DATE, TYPE_ISO_8601_DATE_NON_NULL, startDate),
                Argument.of(PARAM_END_DATE, TYPE_ISO_8601_DATE_NON_NULL, endDate),
                Argument.of(
                        SEVERITY,
                        TYPE_VULNERABILITY_SEVERITY_NON_NULL_LIST,
                        filter.severity(),
                        GitLabVulnerabilitySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> mttrOverTime(
            final LocalDate startDate,
            final LocalDate endDate,
            final Function<GitLabMttrOverTimeBucketSelector, R> selection) {
        return mttrOverTime(
                startDate,
                endDate,
                GitLabSecurityMetricsMttrOverTimeFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R riskScore(
            final GitLabSecurityMetricsRiskScoreFilter filter, final Function<GitLabRiskScoreSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "riskScore",
                child -> selection.apply(new GitLabRiskScoreSelectorImpl(child)),
                Argument.of("hasResolution", "Boolean", filter.hasResolution()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R riskScore(final Function<GitLabRiskScoreSelector, R> selection) {
        return riskScore(GitLabSecurityMetricsRiskScoreFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesByAge(
            final GitLabSecurityMetricsVulnerabilitiesByAgeFilter filter,
            final Function<GitLabVulnerabilitiesByAgeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "vulnerabilitiesByAge",
                child -> selection.apply(new GitLabVulnerabilitiesByAgeSelectorImpl(child)),
                Argument.of(
                        SEVERITY,
                        TYPE_VULNERABILITY_SEVERITY_NON_NULL_LIST,
                        filter.severity(),
                        GitLabVulnerabilitySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesByAge(
            final Function<GitLabVulnerabilitiesByAgeSelector, R> selection) {
        return vulnerabilitiesByAge(
                GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesByIdentifier(
            final GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter filter,
            final Function<GitLabVulnerabilitiesByIdentifierSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "vulnerabilitiesByIdentifier",
                child -> selection.apply(new GitLabVulnerabilitiesByIdentifierSelectorImpl(child)),
                Argument.of(
                        SEVERITY,
                        TYPE_VULNERABILITY_SEVERITY_NON_NULL_LIST,
                        filter.severity(),
                        GitLabVulnerabilitySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesByIdentifier(
            final Function<GitLabVulnerabilitiesByIdentifierSelector, R> selection) {
        return vulnerabilitiesByIdentifier(
                GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilitiesOverTime(
            final LocalDate startDate,
            final LocalDate endDate,
            final Paging paging,
            final GitLabSecurityMetricsVulnerabilitiesOverTimeFilter filter,
            final Function<GitLabVulnerabilitiesOverTimeSelector, R> selection) {
        requireNonNull(startDate, PARAM_START_DATE);
        requireNonNull(endDate, PARAM_END_DATE);
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "vulnerabilitiesOverTime",
                child -> selection.apply(new GitLabVulnerabilitiesOverTimeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(PARAM_START_DATE, TYPE_ISO_8601_DATE_NON_NULL, startDate),
                Argument.of(PARAM_END_DATE, TYPE_ISO_8601_DATE_NON_NULL, endDate),
                Argument.of(
                        SEVERITY,
                        TYPE_VULNERABILITY_SEVERITY_NON_NULL_LIST,
                        filter.severity(),
                        GitLabVulnerabilitySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilitiesOverTime(
            final LocalDate startDate,
            final LocalDate endDate,
            final Paging paging,
            final Function<GitLabVulnerabilitiesOverTimeSelector, R> selection) {
        return vulnerabilitiesOverTime(
                startDate,
                endDate,
                paging,
                GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilitiesPerSeverity(
            final GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter filter,
            final Function<GitLabVulnerabilitiesPerSeveritySelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "vulnerabilitiesPerSeverity",
                child -> selection.apply(new GitLabVulnerabilitiesPerSeveritySelectorImpl(child)),
                Argument.of(PARAM_START_DATE, "ISO8601Date", filter.startDate()),
                Argument.of(PARAM_END_DATE, "ISO8601Date", filter.endDate()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilitiesPerSeverity(
            final Function<GitLabVulnerabilitiesPerSeveritySelector, R> selection) {
        return vulnerabilitiesPerSeverity(
                GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesResolvedBySource(
            final LocalDate startDate,
            final LocalDate endDate,
            final Function<GitLabVulnerabilitiesResolvedBySourceSelector, R> selection) {
        requireNonNull(startDate, PARAM_START_DATE);
        requireNonNull(endDate, PARAM_END_DATE);
        return cursor.list(
                "vulnerabilitiesResolvedBySource",
                child -> selection.apply(new GitLabVulnerabilitiesResolvedBySourceSelectorImpl(child)),
                Argument.of(PARAM_START_DATE, TYPE_ISO_8601_DATE_NON_NULL, startDate),
                Argument.of(PARAM_END_DATE, TYPE_ISO_8601_DATE_NON_NULL, endDate));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilityResolutionFunnel(
            final LocalDate endDate,
            final LocalDate startDate,
            final Function<GitLabVulnerabilityResolutionFunnelSelector, R> selection) {
        requireNonNull(endDate, PARAM_END_DATE);
        requireNonNull(startDate, PARAM_START_DATE);
        return cursor.object(
                "vulnerabilityResolutionFunnel",
                child -> selection.apply(new GitLabVulnerabilityResolutionFunnelSelectorImpl(child)),
                Argument.of(PARAM_END_DATE, TYPE_ISO_8601_DATE_NON_NULL, endDate),
                Argument.of(PARAM_START_DATE, TYPE_ISO_8601_DATE_NON_NULL, startDate));
    }
}
