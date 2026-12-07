package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R agentPresence(
            Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean archived();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> List<R> availableQuickActions(Function<GitLabQuickActionCommandSelector, R> selection);

    int blockedByCount();

    int blockingCount();

    @Nullable Instant closedAt();

    <R extends @Nullable Object> @Nullable R closedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> List<R> commentTemplatesPaths(
            Function<GitLabCommentTemplatePathTypeSelector, R> selection);

    boolean confidential();

    @Nullable String createNoteEmail();

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging,
            GitLabWorkItemDuoWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging, Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection);

    @Nullable String duplicatedToWorkItemUrl();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String externalAuthor();

    <R extends @Nullable Object> R features(Function<GitLabWorkItemFeaturesSelector, R> selection);

    @Nullable Boolean hidden();

    String id();

    String iid();

    boolean imported();

    int lockVersion();

    @Nullable String movedToId();

    @Nullable String movedToWorkItemUrl();

    @Nullable String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String promotedToEpicUrl();

    String reference(GitLabWorkItemReferenceFilter filter);

    String reference();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean showPlanUpgradePromotion();

    GitLabWorkItemState state();

    String title();

    @Nullable String titleHtml();

    Instant updatedAt();

    int userDiscussionsCount();

    <R extends @Nullable Object> R userPermissions(Function<GitLabWorkItemPermissionsSelector, R> selection);

    @Nullable String webPath();

    @Nullable String webUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    <R extends @Nullable Object> List<R> widgets(
            GitLabWorkItemWidgetsFilter filter, Function<GitLabWorkItemWidgetSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    <R extends @Nullable Object> List<R> widgets(Function<GitLabWorkItemWidgetSelector, R> selection);

    <R extends @Nullable Object> R workItemType(Function<GitLabWorkItemTypeSelector, R> selection);
}
