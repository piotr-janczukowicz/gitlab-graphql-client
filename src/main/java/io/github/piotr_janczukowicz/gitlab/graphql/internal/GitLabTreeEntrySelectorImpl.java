package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEntryType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTreeEntrySelectorImpl implements GitLabTreeEntrySelector {

    private final Cursor cursor;

    GitLabTreeEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String flatPath() {
        return cursor.requiredScalar("flatPath", LeafType.STRING);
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
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String sha() {
        return cursor.requiredScalar("sha", LeafType.STRING);
    }

    @Override
    public GitLabEntryType type() {
        return cursor.requiredScalar("type", LeafType.ofEnum(GitLabEntryType::of, GitLabEntryType.TREE));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
