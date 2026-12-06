package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityLockedAncestorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminSetDuoAvailabilityPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAdminSetDuoAvailabilityPayloadSelectorImpl implements GitLabAdminSetDuoAvailabilityPayloadSelector {

    private final Cursor cursor;

    GitLabAdminSetDuoAvailabilityPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean adminLocked() {
        return cursor.scalar("adminLocked", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> affectedAdminLockedDescendants(
            final Paging paging, final Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "affectedAdminLockedDescendants",
                child -> selection.apply(new GitLabAdminDuoAvailabilityLockedAncestorSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable GitLabDuoAvailability availability() {
        return cursor.scalar(
                "availability", LeafType.ofEnum(GitLabDuoAvailability::of, GitLabDuoAvailability.ALWAYS_ON));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R conflictingAncestor(
            final Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection) {
        return cursor.object(
                "conflictingAncestor",
                child -> selection.apply(new GitLabAdminDuoAvailabilityLockedAncestorSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
