package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewFilterWarningTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemSavedViewTypeSelectorImpl implements GitLabWorkItemSavedViewTypeSelector {

    private final Cursor cursor;

    GitLabWorkItemSavedViewTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson displaySettings() {
        return cursor.scalar("displaySettings", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public <R extends @Nullable Object> List<R> filterWarnings(
            final Function<GitLabWorkItemSavedViewFilterWarningTypeSelector, R> selection) {
        return cursor.list(
                "filterWarnings",
                child -> selection.apply(new GitLabWorkItemSavedViewFilterWarningTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabJson filters() {
        return cursor.scalar("filters", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isPrivate() {
        return cursor.requiredScalar("isPrivate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastUpdatedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("lastUpdatedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String namespaceId() {
        return cursor.requiredScalar("namespaceId", LeafType.STRING);
    }

    @Deprecated(since = "18.10")
    @Override
    public boolean privateValue() {
        return cursor.requiredScalar("private", LeafType.BOOLEAN);
    }

    @Override
    public String shareUrl() {
        return cursor.requiredScalar("shareUrl", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabWorkItemSort sort() {
        return cursor.scalar("sort", LeafType.ofEnum(GitLabWorkItemSort::of, GitLabWorkItemSort.CLOSED_AT_ASC));
    }

    @Override
    public boolean subscribed() {
        return cursor.requiredScalar("subscribed", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabSavedViewPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabSavedViewPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItems(
            final Paging paging, final Function<GitLabWorkItemSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "workItems",
                child -> selection.apply(new GitLabWorkItemSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
