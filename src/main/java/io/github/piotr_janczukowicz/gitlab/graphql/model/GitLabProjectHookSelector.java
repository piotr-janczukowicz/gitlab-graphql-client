package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectHookSelector {

    GitLabWebhookAlertStatus alertStatus();

    GitLabWebhookBranchFilterStrategy branchFilterStrategy();

    boolean confidentialIssuesEvents();

    boolean confidentialNoteEvents();

    Instant createdAt();

    <R extends @Nullable Object> List<R> customHeaders(Function<GitLabWebhookCustomHeaderSelector, R> selection);

    @Nullable String customWebhookTemplate();

    boolean deploymentEvents();

    @Nullable String description();

    @Nullable Instant disabledUntil();

    boolean emojiEvents();

    @Nullable Boolean enableSslVerification();

    boolean featureFlagEvents();

    String id();

    boolean issuesEvents();

    boolean jobEvents();

    boolean mergeRequestsEvents();

    boolean milestoneEvents();

    @Nullable String name();

    boolean noteEvents();

    boolean pipelineEvents();

    boolean pushEvents();

    @Nullable String pushEventsBranchFilter();

    boolean releasesEvents();

    boolean resourceAccessTokenEvents();

    boolean signingTokenPresent();

    boolean tagPushEvents();

    boolean tokenPresent();

    String url();

    <R extends @Nullable Object> List<R> urlVariables(Function<GitLabWebhookUrlVariableSelector, R> selection);

    boolean vulnerabilityEvents();

    <R extends @Nullable Object> @Nullable R webhookEvent(
            String id, GitLabProjectHookWebhookEventFilter filter, Function<GitLabWebhookEventSelector, R> selection);

    <R extends @Nullable Object> @Nullable R webhookEvent(String id, Function<GitLabWebhookEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> webhookEvents(
            Paging paging,
            GitLabProjectHookWebhookEventsFilter filter,
            Function<GitLabWebhookEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> webhookEvents(
            Paging paging, Function<GitLabWebhookEventSelector, R> selection);

    boolean wikiPageEvents();
}
