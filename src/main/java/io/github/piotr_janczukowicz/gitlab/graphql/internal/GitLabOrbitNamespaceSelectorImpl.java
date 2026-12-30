package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardPage;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitNamespaceSelectorImpl implements GitLabOrbitNamespaceSelector {

    private final Cursor cursor;

    GitLabOrbitNamespaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R access(final Function<GitLabOrbitAccessSelector, R> selection) {
        return cursor.object("access", child -> selection.apply(new GitLabOrbitAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discoveryCard(
            final GitLabOrbitDiscoveryCardPage page, final Function<GitLabOrbitDiscoveryCardSelector, R> selection) {
        requireNonNull(page, "page");
        return cursor.object(
                "discoveryCard",
                child -> selection.apply(new GitLabOrbitDiscoveryCardSelectorImpl(child)),
                Argument.of("page", "OrbitDiscoveryCardPage!", page, GitLabOrbitDiscoveryCardPage::value));
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant enabledAt() {
        return cursor.scalar("enabledAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R indexing(final Function<GitLabOrbitIndexingSelector, R> selection) {
        return cursor.object("indexing", child -> selection.apply(new GitLabOrbitIndexingSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R indexingStatus(
            final Function<GitLabOrbitIndexingStatusSelector, R> selection) {
        return cursor.object(
                "indexingStatus", child -> selection.apply(new GitLabOrbitIndexingStatusSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R itemCounts(
            final Function<GitLabOrbitItemCountsSelector, R> selection) {
        return cursor.object("itemCounts", child -> selection.apply(new GitLabOrbitItemCountsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trial(final Function<GitLabOrbitTrialSelector, R> selection) {
        return cursor.object("trial", child -> selection.apply(new GitLabOrbitTrialSelectorImpl(child)));
    }
}
