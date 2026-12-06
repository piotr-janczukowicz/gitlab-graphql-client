package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseEvidenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseSelectorImpl implements GitLabReleaseSelector {

    private final Cursor cursor;

    GitLabReleaseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assets(final Function<GitLabReleaseAssetsSelector, R> selection) {
        return cursor.object("assets", child -> selection.apply(new GitLabReleaseAssetsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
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
    public <R extends @Nullable Object> Connection<R> evidences(
            final Paging paging, final Function<GitLabReleaseEvidenceSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "evidences",
                child -> selection.apply(new GitLabReleaseEvidenceSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Boolean historicalRelease() {
        return cursor.scalar("historicalRelease", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R links(final Function<GitLabReleaseLinksSelector, R> selection) {
        return cursor.object("links", child -> selection.apply(new GitLabReleaseLinksSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> milestones(
            final Paging paging, final Function<GitLabMilestoneSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "milestones",
                child -> selection.apply(new GitLabMilestoneSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Instant releasedAt() {
        return cursor.scalar("releasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String tagName() {
        return cursor.scalar("tagName", LeafType.STRING);
    }

    @Override
    public @Nullable String tagPath() {
        return cursor.scalar("tagPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean upcomingRelease() {
        return cursor.scalar("upcomingRelease", LeafType.BOOLEAN);
    }
}
