package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimestampRange;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookAlertStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookBranchFilterStrategy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookCustomHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookUrlVariableSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupHookSelectorImpl implements GitLabGroupHookSelector {
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabGroupHookSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabWebhookAlertStatus alertStatus() {
        return cursor.requiredScalar(
                "alertStatus", LeafType.ofEnum(GitLabWebhookAlertStatus::of, GitLabWebhookAlertStatus.EXECUTABLE));
    }

    @Override
    public GitLabWebhookBranchFilterStrategy branchFilterStrategy() {
        return cursor.requiredScalar(
                "branchFilterStrategy",
                LeafType.ofEnum(GitLabWebhookBranchFilterStrategy::of, GitLabWebhookBranchFilterStrategy.WILDCARD));
    }

    @Override
    public boolean confidentialIssuesEvents() {
        return cursor.requiredScalar("confidentialIssuesEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean confidentialNoteEvents() {
        return cursor.requiredScalar("confidentialNoteEvents", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> customHeaders(
            final Function<GitLabWebhookCustomHeaderSelector, R> selection) {
        return cursor.list("customHeaders", child -> selection.apply(new GitLabWebhookCustomHeaderSelectorImpl(child)));
    }

    @Override
    public @Nullable String customWebhookTemplate() {
        return cursor.scalar("customWebhookTemplate", LeafType.STRING);
    }

    @Override
    public boolean deploymentEvents() {
        return cursor.requiredScalar("deploymentEvents", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable Instant disabledUntil() {
        return cursor.scalar("disabledUntil", LeafType.INSTANT);
    }

    @Override
    public boolean emojiEvents() {
        return cursor.requiredScalar("emojiEvents", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean enableSslVerification() {
        return cursor.scalar("enableSslVerification", LeafType.BOOLEAN);
    }

    @Override
    public boolean featureFlagEvents() {
        return cursor.requiredScalar("featureFlagEvents", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public boolean issuesEvents() {
        return cursor.requiredScalar("issuesEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean jobEvents() {
        return cursor.requiredScalar("jobEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean memberEvents() {
        return cursor.requiredScalar("memberEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean mergeRequestsEvents() {
        return cursor.requiredScalar("mergeRequestsEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean milestoneEvents() {
        return cursor.requiredScalar("milestoneEvents", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public boolean noteEvents() {
        return cursor.requiredScalar("noteEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean pipelineEvents() {
        return cursor.requiredScalar("pipelineEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean projectEvents() {
        return cursor.requiredScalar("projectEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean pushEvents() {
        return cursor.requiredScalar("pushEvents", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String pushEventsBranchFilter() {
        return cursor.scalar("pushEventsBranchFilter", LeafType.STRING);
    }

    @Override
    public boolean releasesEvents() {
        return cursor.requiredScalar("releasesEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean resourceAccessTokenEvents() {
        return cursor.requiredScalar("resourceAccessTokenEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean signingTokenPresent() {
        return cursor.requiredScalar("signingTokenPresent", LeafType.BOOLEAN);
    }

    @Override
    public boolean subgroupEvents() {
        return cursor.requiredScalar("subgroupEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean tagPushEvents() {
        return cursor.requiredScalar("tagPushEvents", LeafType.BOOLEAN);
    }

    @Override
    public boolean tokenPresent() {
        return cursor.requiredScalar("tokenPresent", LeafType.BOOLEAN);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> urlVariables(
            final Function<GitLabWebhookUrlVariableSelector, R> selection) {
        return cursor.list("urlVariables", child -> selection.apply(new GitLabWebhookUrlVariableSelectorImpl(child)));
    }

    @Override
    public boolean vulnerabilityEvents() {
        return cursor.requiredScalar("vulnerabilityEvents", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R webhookEvent(
            final String id,
            final GitLabGroupHookWebhookEventFilter filter,
            final Function<GitLabWebhookEventSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(filter, "filter");
        return cursor.object(
                "webhookEvent",
                child -> selection.apply(new GitLabWebhookEventSelectorImpl(child)),
                Argument.of(
                        "timestampRange", "TimestampRange", filter.timestampRange(), GitLabTimestampRange::toVariable),
                Argument.of(PARAM_ID, "WebHookLogID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R webhookEvent(
            final String id, final Function<GitLabWebhookEventSelector, R> selection) {
        return webhookEvent(
                id, GitLabGroupHookWebhookEventFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> webhookEvents(
            final Paging paging,
            final GitLabGroupHookWebhookEventsFilter filter,
            final Function<GitLabWebhookEventSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "webhookEvents",
                child -> selection.apply(new GitLabWebhookEventSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "timestampRange", "TimestampRange", filter.timestampRange(), GitLabTimestampRange::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> webhookEvents(
            final Paging paging, final Function<GitLabWebhookEventSelector, R> selection) {
        return webhookEvents(
                paging, GitLabGroupHookWebhookEventsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean wikiPageEvents() {
        return cursor.requiredScalar("wikiPageEvents", LeafType.BOOLEAN);
    }
}
