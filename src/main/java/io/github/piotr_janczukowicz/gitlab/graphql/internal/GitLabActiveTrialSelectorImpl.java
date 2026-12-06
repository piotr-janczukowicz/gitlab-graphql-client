package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabActiveTrialSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabActiveTrialSelectorImpl implements GitLabActiveTrialSelector {

    private final Cursor cursor;

    GitLabActiveTrialSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate endDate() {
        return cursor.scalar("endDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }
}
