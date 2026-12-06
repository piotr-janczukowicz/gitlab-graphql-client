package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectFeatureAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectFeatureAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectFeatureAccessSelectorImpl implements GitLabProjectFeatureAccessSelector {

    private final Cursor cursor;

    GitLabProjectFeatureAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer integerValue() {
        return cursor.scalar("integerValue", LeafType.INT);
    }

    @Override
    public @Nullable GitLabProjectFeatureAccessLevel stringValue() {
        return cursor.scalar(
                "stringValue",
                LeafType.ofEnum(GitLabProjectFeatureAccessLevel::of, GitLabProjectFeatureAccessLevel.DISABLED));
    }
}
