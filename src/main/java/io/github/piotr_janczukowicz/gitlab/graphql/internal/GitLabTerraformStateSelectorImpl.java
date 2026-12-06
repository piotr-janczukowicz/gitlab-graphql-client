package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformStateSelectorImpl implements GitLabTerraformStateSelector {

    private final Cursor cursor;

    GitLabTerraformStateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant deletedAt() {
        return cursor.scalar("deletedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestVersion(
            final Function<GitLabTerraformStateVersionSelector, R> selection) {
        return cursor.object(
                "latestVersion", child -> selection.apply(new GitLabTerraformStateVersionSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant lockedAt() {
        return cursor.scalar("lockedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lockedByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("lockedByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Instant permanentDeletionAt() {
        return cursor.scalar("permanentDeletionAt", LeafType.INSTANT);
    }

    @Override
    public boolean protectionRuleExists() {
        return cursor.requiredScalar("protectionRuleExists", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabTerraformStateVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabTerraformStateVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
