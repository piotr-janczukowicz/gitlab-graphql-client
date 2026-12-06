package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsTagsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryDetailsTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryDetailsSelectorImpl implements GitLabContainerRepositoryDetailsSelector {

    private static final String TYPE_STRING = "String";
    private static final String PARAM_NAME = "name";

    private final Cursor cursor;

    GitLabContainerRepositoryDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabContainerRepositoryCleanupStatus expirationPolicyCleanupStatus() {
        return cursor.scalar(
                "expirationPolicyCleanupStatus",
                LeafType.ofEnum(
                        GitLabContainerRepositoryCleanupStatus::of,
                        GitLabContainerRepositoryCleanupStatus.UNSCHEDULED));
    }

    @Override
    public @Nullable Instant expirationPolicyStartedAt() {
        return cursor.scalar("expirationPolicyStartedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer lastCleanupDeletedTagsCount() {
        return cursor.scalar("lastCleanupDeletedTagsCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant lastPublishedAt() {
        return cursor.scalar("lastPublishedAt", LeafType.INSTANT);
    }

    @Override
    public String location() {
        return cursor.requiredScalar("location", LeafType.STRING);
    }

    @Override
    public @Nullable String manifest(final String reference) {
        requireNonNull(reference, "reference");
        return cursor.scalar("manifest", LeafType.STRING, Argument.of("reference", "String!", reference));
    }

    @Deprecated(since = "17.0")
    @Override
    public String migrationState() {
        return cursor.requiredScalar("migrationState", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar(PARAM_NAME, LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean protectionRuleExists() {
        return cursor.requiredScalar("protectionRuleExists", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double size() {
        return cursor.scalar("size", LeafType.FLOAT);
    }

    @Override
    public @Nullable GitLabContainerRepositoryStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabContainerRepositoryStatus::of, GitLabContainerRepositoryStatus.DELETE_SCHEDULED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tagDetails(
            final String name, final Function<GitLabContainerRepositoryTagDetailsSelector, R> selection) {
        requireNonNull(name, PARAM_NAME);
        return cursor.object(
                "tagDetails",
                child -> selection.apply(new GitLabContainerRepositoryTagDetailsSelectorImpl(child)),
                Argument.of(PARAM_NAME, "String!", name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tags(
            final Paging paging,
            final GitLabContainerRepositoryDetailsTagsFilter filter,
            final Function<GitLabContainerRepositoryTagSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "tags",
                child -> selection.apply(new GitLabContainerRepositoryTagSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "sort", "ContainerRepositoryTagSort", filter.sort(), GitLabContainerRepositoryTagSort::value),
                Argument.of(PARAM_NAME, TYPE_STRING, filter.name()),
                Argument.of("referrers", "Boolean", filter.referrers()),
                Argument.of("referrerType", TYPE_STRING, filter.referrerType()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tags(
            final Paging paging, final Function<GitLabContainerRepositoryTagSelector, R> selection) {
        return tags(
                paging,
                GitLabContainerRepositoryDetailsTagsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public int tagsCount() {
        return cursor.requiredScalar("tagsCount", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabContainerRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabContainerRepositoryPermissionsSelectorImpl(child)));
    }
}
