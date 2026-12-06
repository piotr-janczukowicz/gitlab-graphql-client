package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityLockedAncestorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminDuoAvailabilityNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAdminDuoAvailabilityNamespaceSelectorImpl implements GitLabAdminDuoAvailabilityNamespaceSelector {

    private final Cursor cursor;

    GitLabAdminDuoAvailabilityNamespaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminLocked() {
        return cursor.requiredScalar("adminLocked", LeafType.BOOLEAN);
    }

    @Override
    public GitLabDuoAvailability duoAvailability() {
        return cursor.requiredScalar(
                "duoAvailability", LeafType.ofEnum(GitLabDuoAvailability::of, GitLabDuoAvailability.ALWAYS_ON));
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabDuoAvailability inheritedValue() {
        return cursor.requiredScalar(
                "inheritedValue", LeafType.ofEnum(GitLabDuoAvailability::of, GitLabDuoAvailability.ALWAYS_ON));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lockedByAncestor(
            final Function<GitLabAdminDuoAvailabilityLockedAncestorSelector, R> selection) {
        return cursor.object(
                "lockedByAncestor",
                child -> selection.apply(new GitLabAdminDuoAvailabilityLockedAncestorSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
