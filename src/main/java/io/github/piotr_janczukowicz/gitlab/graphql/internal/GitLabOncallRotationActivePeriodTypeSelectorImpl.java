package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationActivePeriodTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOncallRotationActivePeriodTypeSelectorImpl implements GitLabOncallRotationActivePeriodTypeSelector {

    private final Cursor cursor;

    GitLabOncallRotationActivePeriodTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String endTime() {
        return cursor.scalar("endTime", LeafType.STRING);
    }

    @Override
    public @Nullable String startTime() {
        return cursor.scalar("startTime", LeafType.STRING);
    }
}
