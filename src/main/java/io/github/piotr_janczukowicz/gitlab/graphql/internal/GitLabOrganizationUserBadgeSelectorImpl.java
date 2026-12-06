package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserBadgeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabOrganizationUserBadgeSelectorImpl implements GitLabOrganizationUserBadgeSelector {

    private final Cursor cursor;

    GitLabOrganizationUserBadgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String text() {
        return cursor.requiredScalar("text", LeafType.STRING);
    }

    @Override
    public String variant() {
        return cursor.requiredScalar("variant", LeafType.STRING);
    }
}
