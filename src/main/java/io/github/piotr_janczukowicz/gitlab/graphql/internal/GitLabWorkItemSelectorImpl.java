package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommentTemplatePathTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDuoWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemFeaturesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemReferenceFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemSelectorImpl implements GitLabWorkItemSelector {
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabWorkItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPresence(
            final Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection) {
        return cursor.object(
                "agentPresence", child -> selection.apply(new GitLabDuoWorkflowAgentPresenceSelectorImpl(child)));
    }

    @Override
    public boolean archived() {
        return cursor.requiredScalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> availableQuickActions(
            final Function<GitLabQuickActionCommandSelector, R> selection) {
        return cursor.list(
                "availableQuickActions", child -> selection.apply(new GitLabQuickActionCommandSelectorImpl(child)));
    }

    @Override
    public int blockedByCount() {
        return cursor.requiredScalar("blockedByCount", LeafType.INT);
    }

    @Override
    public int blockingCount() {
        return cursor.requiredScalar("blockingCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R closedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("closedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> commentTemplatesPaths(
            final Function<GitLabCommentTemplatePathTypeSelector, R> selection) {
        return cursor.requiredList(
                "commentTemplatesPaths",
                child -> selection.apply(new GitLabCommentTemplatePathTypeSelectorImpl(child)));
    }

    @Override
    public boolean confidential() {
        return cursor.requiredScalar("confidential", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String createNoteEmail() {
        return cursor.scalar("createNoteEmail", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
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
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging,
            final GitLabWorkItemDuoWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "duoWorkflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowWorkItemLinkSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "linkType",
                        "DuoWorkflowWorkItemLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowWorkItemLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowWorkItemLinkSelector, R> selection) {
        return duoWorkflowLinks(
                paging, GitLabWorkItemDuoWorkflowLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String duplicatedToWorkItemUrl() {
        return cursor.scalar("duplicatedToWorkItemUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String externalAuthor() {
        return cursor.scalar("externalAuthor", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R features(final Function<GitLabWorkItemFeaturesSelector, R> selection) {
        return cursor.requiredObject(
                "features", child -> selection.apply(new GitLabWorkItemFeaturesSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean hidden() {
        return cursor.scalar("hidden", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String iid() {
        return cursor.requiredScalar("iid", LeafType.STRING);
    }

    @Override
    public boolean imported() {
        return cursor.requiredScalar("imported", LeafType.BOOLEAN);
    }

    @Override
    public int lockVersion() {
        return cursor.requiredScalar("lockVersion", LeafType.INT);
    }

    @Override
    public @Nullable String movedToId() {
        return cursor.scalar("movedToId", LeafType.STRING);
    }

    @Override
    public @Nullable String movedToWorkItemUrl() {
        return cursor.scalar("movedToWorkItemUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String promotedToEpicUrl() {
        return cursor.scalar("promotedToEpicUrl", LeafType.STRING);
    }

    @Override
    public String reference(final GitLabWorkItemReferenceFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("reference", LeafType.STRING, Argument.of("full", "Boolean", filter.full()));
    }

    @Override
    public String reference() {
        return reference(GitLabWorkItemReferenceFilterBuilder.builder().build());
    }

    @Override
    public boolean showPlanUpgradePromotion() {
        return cursor.requiredScalar("showPlanUpgradePromotion", LeafType.BOOLEAN);
    }

    @Override
    public GitLabWorkItemState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabWorkItemState::of, GitLabWorkItemState.OPEN));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleHtml() {
        return cursor.scalar("titleHtml", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public int userDiscussionsCount() {
        return cursor.requiredScalar("userDiscussionsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabWorkItemPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabWorkItemPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }

    @Deprecated(since = "19.7")
    @Override
    public <R extends @Nullable Object> List<R> widgets(
            final GitLabWorkItemWidgetsFilter filter, final Function<GitLabWorkItemWidgetSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "widgets",
                child -> selection.apply(new GitLabWorkItemWidgetSelectorImpl(child)),
                Argument.of(
                        "exceptTypes", "[WorkItemWidgetType!]", filter.exceptTypes(), GitLabWorkItemWidgetType::value),
                Argument.of("onlyTypes", "[WorkItemWidgetType!]", filter.onlyTypes(), GitLabWorkItemWidgetType::value));
    }

    @Deprecated(since = "19.7")
    @Override
    public <R extends @Nullable Object> List<R> widgets(final Function<GitLabWorkItemWidgetSelector, R> selection) {
        return widgets(GitLabWorkItemWidgetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R workItemType(final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.requiredObject(
                "workItemType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
