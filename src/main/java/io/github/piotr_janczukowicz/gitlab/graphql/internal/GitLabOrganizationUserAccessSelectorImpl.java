package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrganizationUserAccessSelectorImpl implements GitLabOrganizationUserAccessSelector {

    private final Cursor cursor;

    GitLabOrganizationUserAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer integerValue() {
        return cursor.scalar("integerValue", LeafType.INT);
    }

    @Override
    public @Nullable GitLabOrganizationUserAccessLevel stringValue() {
        return cursor.scalar(
                "stringValue",
                LeafType.ofEnum(GitLabOrganizationUserAccessLevel::of, GitLabOrganizationUserAccessLevel.DEFAULT));
    }
}
