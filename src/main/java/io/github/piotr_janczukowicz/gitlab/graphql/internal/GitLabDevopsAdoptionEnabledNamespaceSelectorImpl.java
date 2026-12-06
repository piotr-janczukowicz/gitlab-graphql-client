package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionSnapshotSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDevopsAdoptionEnabledNamespaceSelectorImpl implements GitLabDevopsAdoptionEnabledNamespaceSelector {

    private final Cursor cursor;

    GitLabDevopsAdoptionEnabledNamespaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R displayNamespace(
            final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("displayNamespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestSnapshot(
            final Function<GitLabDevopsAdoptionSnapshotSelector, R> selection) {
        return cursor.object(
                "latestSnapshot", child -> selection.apply(new GitLabDevopsAdoptionSnapshotSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snapshots(
            final Paging paging,
            final GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter filter,
            final Function<GitLabDevopsAdoptionSnapshotSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "snapshots",
                child -> selection.apply(new GitLabDevopsAdoptionSnapshotSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("endTimeBefore", "Time", filter.endTimeBefore()),
                Argument.of("endTimeAfter", "Time", filter.endTimeAfter()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> snapshots(
            final Paging paging, final Function<GitLabDevopsAdoptionSnapshotSelector, R> selection) {
        return snapshots(
                paging,
                GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
