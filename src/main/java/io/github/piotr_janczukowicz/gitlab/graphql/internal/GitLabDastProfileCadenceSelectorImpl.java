package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceUnit;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDastProfileCadenceSelectorImpl implements GitLabDastProfileCadenceSelector {

    private final Cursor cursor;

    GitLabDastProfileCadenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public @Nullable GitLabDastProfileCadenceUnit unit() {
        return cursor.scalar(
                "unit", LeafType.ofEnum(GitLabDastProfileCadenceUnit::of, GitLabDastProfileCadenceUnit.DAY));
    }
}
