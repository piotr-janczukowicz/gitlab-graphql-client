package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetAgentPlanSelector {

    boolean aiPlanningEnabled();

    @Nullable String content();

    @Nullable String contentHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabWorkItemAgentPlanGenerationStatus generationStatus();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean hasContent();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String latestWorkflowId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer openQuestionsCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> questions(
            Paging paging, Function<GitLabWorkItemAgentPlanQuestionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer readinessScore();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String readinessScoreFeedback();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String readinessScoreFeedbackHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabWorkItemAgentPlanReadinessScoreStatus readinessScoreStatus();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R softwareFactory(
            Function<GitLabWorkItemSoftwareFactorySelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant updatedAt();
}
