package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabIterationCadenceSelectorImpl implements GitLabIterationCadenceSelector {

    private final Cursor cursor;

    GitLabIterationCadenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean automatic() {
        return cursor.scalar("automatic", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable Integer durationInWeeks() {
        return cursor.scalar("durationInWeeks", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer iterationsInAdvance() {
        return cursor.scalar("iterationsInAdvance", LeafType.INT);
    }

    @Override
    public boolean rollOver() {
        return cursor.requiredScalar("rollOver", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }
}
