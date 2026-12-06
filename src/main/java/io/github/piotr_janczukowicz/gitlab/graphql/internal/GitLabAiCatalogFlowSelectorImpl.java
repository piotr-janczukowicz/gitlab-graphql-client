package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowEffectiveVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowEffectiveVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowLatestVersionFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowLatestVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogFlowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemConsumerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVerificationLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiCatalogFlowSelectorImpl implements GitLabAiCatalogFlowSelector {
    private static final String PARAM_GROUP_ID = "groupId";
    private static final String PARAM_PROJECT_ID = "projectId";

    private final Cursor cursor;

    GitLabAiCatalogFlowSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean acceptsTriggerGoal() {
        return cursor.requiredScalar("acceptsTriggerGoal", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configurationForGroup(
            final String groupId, final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        requireNonNull(groupId, PARAM_GROUP_ID);
        return cursor.object(
                "configurationForGroup",
                child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)),
                Argument.of(PARAM_GROUP_ID, "GroupID!", groupId));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configurationForProject(
            final String projectId, final Function<GitLabAiCatalogItemConsumerSelector, R> selection) {
        requireNonNull(projectId, PARAM_PROJECT_ID);
        return cursor.object(
                "configurationForProject",
                child -> selection.apply(new GitLabAiCatalogItemConsumerSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_ID, "ProjectID!", projectId));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHtml() {
        return cursor.scalar("descriptionHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R effectiveVersion(
            final GitLabAiCatalogFlowEffectiveVersionFilter filter,
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "effectiveVersion",
                child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)),
                Argument.of(PARAM_PROJECT_ID, "ProjectID", filter.projectId()),
                Argument.of(PARAM_GROUP_ID, "GroupID", filter.groupId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R effectiveVersion(
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        return effectiveVersion(
                GitLabAiCatalogFlowEffectiveVersionFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean foundational() {
        return cursor.requiredScalar("foundational", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String foundationalFlowReference() {
        return cursor.scalar("foundationalFlowReference", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean hasDirectProjectConfigurationsInGroup(final String groupId) {
        requireNonNull(groupId, PARAM_GROUP_ID);
        return cursor.scalar(
                "hasDirectProjectConfigurationsInGroup",
                LeafType.BOOLEAN,
                Argument.of(PARAM_GROUP_ID, "GroupID!", groupId));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isEnabledInManagedByProject() {
        return cursor.requiredScalar("isEnabledInManagedByProject", LeafType.BOOLEAN);
    }

    @Override
    public GitLabAiCatalogItemType itemType() {
        return cursor.requiredScalar(
                "itemType", LeafType.ofEnum(GitLabAiCatalogItemType::of, GitLabAiCatalogItemType.AGENT));
    }

    @Override
    public int last30DayUsageCount() {
        return cursor.requiredScalar("last30DayUsageCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestVersion(
            final GitLabAiCatalogFlowLatestVersionFilter filter,
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "latestVersion",
                child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)),
                Argument.of("released", "Boolean", filter.released()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestVersion(
            final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        return latestVersion(
                GitLabAiCatalogFlowLatestVersionFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Deprecated(since = "19.3")
    @Override
    public boolean isPublic() {
        return cursor.requiredScalar("public", LeafType.BOOLEAN);
    }

    @Override
    public boolean schedulable() {
        return cursor.requiredScalar("schedulable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean softDeleted() {
        return cursor.scalar("softDeleted", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant softDeletedAt() {
        return cursor.scalar("softDeletedAt", LeafType.INSTANT);
    }

    @Override
    public int starCount() {
        return cursor.requiredScalar("starCount", LeafType.INT);
    }

    @Override
    public boolean starred() {
        return cursor.requiredScalar("starred", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabAiCatalogItemPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabAiCatalogItemPermissionsSelectorImpl(child)));
    }

    @Override
    public GitLabAiCatalogItemVerificationLevel verificationLevel() {
        return cursor.requiredScalar(
                "verificationLevel",
                LeafType.ofEnum(
                        GitLabAiCatalogItemVerificationLevel::of,
                        GitLabAiCatalogItemVerificationLevel.GITLAB_MAINTAINED));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabAiCatalogItemVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabAiCatalogItemVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public GitLabAiCatalogItemVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(GitLabAiCatalogItemVisibility::of, GitLabAiCatalogItemVisibility.PRIVATE));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
