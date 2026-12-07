package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanQuestionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAgentPlanReadinessScoreStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSoftwareFactorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetAgentPlanSelectorImpl implements GitLabWorkItemWidgetAgentPlanSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetAgentPlanSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean aiPlanningEnabled() {
        return cursor.requiredScalar("aiPlanningEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String contentHtml() {
        return cursor.scalar("contentHtml", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkItemAgentPlanGenerationStatus generationStatus() {
        return cursor.scalar(
                "generationStatus",
                LeafType.ofEnum(
                        GitLabWorkItemAgentPlanGenerationStatus::of,
                        GitLabWorkItemAgentPlanGenerationStatus.NOT_STARTED));
    }

    @Override
    public boolean hasContent() {
        return cursor.requiredScalar("hasContent", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String latestWorkflowId() {
        return cursor.scalar("latestWorkflowId", LeafType.STRING);
    }

    @Override
    public @Nullable Integer openQuestionsCount() {
        return cursor.scalar("openQuestionsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> questions(
            final Paging paging, final Function<GitLabWorkItemAgentPlanQuestionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "questions",
                child -> selection.apply(new GitLabWorkItemAgentPlanQuestionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer readinessScore() {
        return cursor.scalar("readinessScore", LeafType.INT);
    }

    @Override
    public @Nullable String readinessScoreFeedback() {
        return cursor.scalar("readinessScoreFeedback", LeafType.STRING);
    }

    @Override
    public @Nullable String readinessScoreFeedbackHtml() {
        return cursor.scalar("readinessScoreFeedbackHtml", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkItemAgentPlanReadinessScoreStatus readinessScoreStatus() {
        return cursor.scalar(
                "readinessScoreStatus",
                LeafType.ofEnum(
                        GitLabWorkItemAgentPlanReadinessScoreStatus::of,
                        GitLabWorkItemAgentPlanReadinessScoreStatus.EVALUATED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R softwareFactory(
            final Function<GitLabWorkItemSoftwareFactorySelector, R> selection) {
        return cursor.object(
                "softwareFactory", child -> selection.apply(new GitLabWorkItemSoftwareFactorySelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
