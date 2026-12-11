package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCommitSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> agentSessions(
            Paging paging, Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String authorEmail();

    @Nullable String authorGravatar();

    @Nullable String authorName();

    @Nullable OffsetDateTime authoredDate();

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable OffsetDateTime committedDate();

    @Nullable String committerEmail();

    @Nullable String committerName();

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> List<R> diffStats(Function<GitLabDiffStatsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R diffStatsSummary(Function<GitLabDiffStatsSummarySelector, R> selection);

    <R extends @Nullable Object> List<R> diffs(Function<GitLabDiffSelector, R> selection);

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    @Nullable String fullTitle();

    @Nullable String fullTitleHtml();

    boolean hasAgentSession();

    String id();

    <R extends @Nullable Object> @Nullable R latestPipeline(
            GitLabCommitLatestPipelineFilter filter, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> @Nullable R latestPipeline(Function<GitLabPipelineSelector, R> selection);

    @Nullable String message();

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging, GitLabCommitNotesFilter filter, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    @Nullable String parentSha();

    <R extends @Nullable Object> Connection<R> pipelines(
            Paging paging, GitLabCommitPipelinesFilter filter, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelines(Paging paging, Function<GitLabPipelineSelector, R> selection);

    String sha();

    String shortId();

    <R extends @Nullable Object> @Nullable R signature(Function<GitLabCommitSignatureSelector, R> selection);

    @Nullable String signatureHtml();

    List<String> tags();

    @Nullable String title();

    @Nullable String titleHtml();

    String webPath();

    String webUrl();
}
