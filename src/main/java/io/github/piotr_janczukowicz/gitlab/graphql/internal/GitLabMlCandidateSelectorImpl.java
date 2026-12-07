package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateParamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlCandidateSelectorImpl implements GitLabMlCandidateSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabMlCandidateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R links(final Function<GitLabMlCandidateLinksSelector, R> selection) {
        return cursor.requiredObject("_links", child -> selection.apply(new GitLabMlCandidateLinksSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciJob(final Function<GitLabCiJobSelector, R> selection) {
        return cursor.object("ciJob", child -> selection.apply(new GitLabCiJobSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String eid() {
        return cursor.requiredScalar("eid", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int iid() {
        return cursor.requiredScalar("iid", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> latestMetrics(
            final Paging paging, final Function<GitLabMlCandidateLatestMetricSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "latestMetrics",
                child -> selection.apply(new GitLabMlCandidateLatestMetricSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> metadata(
            final Paging paging, final Function<GitLabMlCandidateMetadataSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "metadata",
                child -> selection.apply(new GitLabMlCandidateMetadataSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> metrics(
            final Paging paging,
            final GitLabMlCandidateMetricsFilter filter,
            final Function<GitLabMlCandidateMetricSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "metrics",
                child -> selection.apply(new GitLabMlCandidateMetricSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("name", TYPE_STRING, filter.name()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> metrics(
            final Paging paging, final Function<GitLabMlCandidateMetricSelector, R> selection) {
        return metrics(paging, GitLabMlCandidateMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> params(
            final Paging paging, final Function<GitLabMlCandidateParamSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "params",
                child -> selection.apply(new GitLabMlCandidateParamSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }
}
