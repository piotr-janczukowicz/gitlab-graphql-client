package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAccessLevelSelectorImpl implements GitLabAccessLevelSelector {

    private final Cursor cursor;

    GitLabAccessLevelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String humanAccess() {
        return cursor.scalar("humanAccess", LeafType.STRING);
    }

    @Override
    public @Nullable Integer integerValue() {
        return cursor.scalar("integerValue", LeafType.INT);
    }

    @Override
    public @Nullable GitLabAccessLevelEnum stringValue() {
        return cursor.scalar(
                "stringValue", LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }
}
