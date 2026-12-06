package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetRolloutsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetRolloutsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdVersionSetSelectorImpl implements GitLabCdVersionSetSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabCdVersionSetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R application(
            final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.object("application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String entriesDigest() {
        return cursor.scalar("entriesDigest", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rollouts(
            final Paging paging,
            final GitLabCdVersionSetRolloutsFilter filter,
            final Function<GitLabCdRolloutSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "rollouts",
                child -> selection.apply(new GitLabCdRolloutSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("statuses", "[CdRolloutStatus!]", filter.statuses(), GitLabCdRolloutStatus::value),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rollouts(
            final Paging paging, final Function<GitLabCdRolloutSelector, R> selection) {
        return rollouts(
                paging, GitLabCdVersionSetRolloutsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable GitLabCdVersionSetStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabCdVersionSetStatus::of, GitLabCdVersionSetStatus.DEPLOYING));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versionSetEntries(
            final Paging paging, final Function<GitLabCdVersionSetEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "versionSetEntries",
                child -> selection.apply(new GitLabCdVersionSetEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }
}
