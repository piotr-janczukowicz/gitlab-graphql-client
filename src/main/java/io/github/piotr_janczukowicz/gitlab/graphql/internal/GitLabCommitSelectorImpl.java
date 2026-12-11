package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitLatestPipelineFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitLatestPipelineFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitNotesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitPipelinesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitPipelinesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffStatsSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScopeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCommitSelectorImpl implements GitLabCommitSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabCommitSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> agentSessions(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "agentSessions",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String authorEmail() {
        return cursor.scalar("authorEmail", LeafType.STRING);
    }

    @Override
    public @Nullable String authorGravatar() {
        return cursor.scalar("authorGravatar", LeafType.STRING);
    }

    @Override
    public @Nullable String authorName() {
        return cursor.scalar("authorName", LeafType.STRING);
    }

    @Override
    public @Nullable OffsetDateTime authoredDate() {
        return cursor.scalar("authoredDate", LeafType.OFFSET_DATE_TIME);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> commenters(
            final Paging paging, final Function<GitLabUserCoreSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "commenters",
                child -> selection.apply(new GitLabUserCoreSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable OffsetDateTime committedDate() {
        return cursor.scalar("committedDate", LeafType.OFFSET_DATE_TIME);
    }

    @Override
    public @Nullable String committerEmail() {
        return cursor.scalar("committerEmail", LeafType.STRING);
    }

    @Override
    public @Nullable String committerName() {
        return cursor.scalar("committerName", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> diffStats(final Function<GitLabDiffStatsSelector, R> selection) {
        return cursor.list("diffStats", child -> selection.apply(new GitLabDiffStatsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R diffStatsSummary(
            final Function<GitLabDiffStatsSummarySelector, R> selection) {
        return cursor.object(
                "diffStatsSummary", child -> selection.apply(new GitLabDiffStatsSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> diffs(final Function<GitLabDiffSelector, R> selection) {
        return cursor.list("diffs", child -> selection.apply(new GitLabDiffSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> discussions(
            final Paging paging, final Function<GitLabDiscussionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "discussions",
                child -> selection.apply(new GitLabDiscussionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String fullTitle() {
        return cursor.scalar("fullTitle", LeafType.STRING);
    }

    @Override
    public @Nullable String fullTitleHtml() {
        return cursor.scalar("fullTitleHtml", LeafType.STRING);
    }

    @Override
    public boolean hasAgentSession() {
        return cursor.requiredScalar("hasAgentSession", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestPipeline(
            final GitLabCommitLatestPipelineFilter filter, final Function<GitLabPipelineSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "latestPipeline",
                child -> selection.apply(new GitLabPipelineSelectorImpl(child)),
                Argument.of("ref", TYPE_STRING, filter.ref()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestPipeline(
            final Function<GitLabPipelineSelector, R> selection) {
        return latestPipeline(GitLabCommitLatestPipelineFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging,
            final GitLabCommitNotesFilter filter,
            final Function<GitLabNoteSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "notes",
                child -> selection.apply(new GitLabNoteSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_FILTER, "NotesFilterType", filter.filter(), GitLabNotesFilterType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> notes(
            final Paging paging, final Function<GitLabNoteSelector, R> selection) {
        return notes(paging, GitLabCommitNotesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String parentSha() {
        return cursor.scalar("parentSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelines(
            final Paging paging,
            final GitLabCommitPipelinesFilter filter,
            final Function<GitLabPipelineSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "pipelines",
                child -> selection.apply(new GitLabPipelineSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("status", "PipelineStatusEnum", filter.status(), GitLabPipelineStatusEnum::value),
                Argument.of("scope", "PipelineScopeEnum", filter.scope(), GitLabPipelineScopeEnum::value),
                Argument.of("ref", TYPE_STRING, filter.ref()),
                Argument.of("refType", "RefType", filter.refType(), GitLabRefType::value),
                Argument.of("sha", TYPE_STRING, filter.sha()),
                Argument.of("source", TYPE_STRING, filter.source()),
                Argument.of("ids", "[ID!]", filter.ids()),
                Argument.of("updatedAfter", "Time", filter.updatedAfter()),
                Argument.of("updatedBefore", "Time", filter.updatedBefore()),
                Argument.of("username", TYPE_STRING, filter.username()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelines(
            final Paging paging, final Function<GitLabPipelineSelector, R> selection) {
        return pipelines(paging, GitLabCommitPipelinesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String sha() {
        return cursor.requiredScalar("sha", LeafType.STRING);
    }

    @Override
    public String shortId() {
        return cursor.requiredScalar("shortId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R signature(
            final Function<GitLabCommitSignatureSelector, R> selection) {
        return cursor.object("signature", child -> selection.apply(new GitLabCommitSignatureSelectorImpl(child)));
    }

    @Override
    public @Nullable String signatureHtml() {
        return cursor.scalar("signatureHtml", LeafType.STRING);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleHtml() {
        return cursor.scalar("titleHtml", LeafType.STRING);
    }

    @Override
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
