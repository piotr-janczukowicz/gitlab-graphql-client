package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionAnalyticsContributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContributionAnalyticsContributionSelectorImpl
        implements GitLabContributionAnalyticsContributionSelector {

    private final Cursor cursor;

    GitLabContributionAnalyticsContributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer issuesClosed() {
        return cursor.scalar("issuesClosed", LeafType.INT);
    }

    @Override
    public @Nullable Integer issuesCreated() {
        return cursor.scalar("issuesCreated", LeafType.INT);
    }

    @Override
    public @Nullable Integer mergeRequestsApproved() {
        return cursor.scalar("mergeRequestsApproved", LeafType.INT);
    }

    @Override
    public @Nullable Integer mergeRequestsClosed() {
        return cursor.scalar("mergeRequestsClosed", LeafType.INT);
    }

    @Override
    public @Nullable Integer mergeRequestsCreated() {
        return cursor.scalar("mergeRequestsCreated", LeafType.INT);
    }

    @Override
    public @Nullable Integer mergeRequestsMerged() {
        return cursor.scalar("mergeRequestsMerged", LeafType.INT);
    }

    @Override
    public @Nullable Integer repoPushed() {
        return cursor.scalar("repoPushed", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalEvents() {
        return cursor.scalar("totalEvents", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
