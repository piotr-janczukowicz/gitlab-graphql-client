package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileScheduleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastProfileScheduleSelectorImpl implements GitLabDastProfileScheduleSelector {

    private final Cursor cursor;

    GitLabDastProfileScheduleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cadence(
            final Function<GitLabDastProfileCadenceSelector, R> selection) {
        return cursor.object("cadence", child -> selection.apply(new GitLabDastProfileCadenceSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean ownerValid() {
        return cursor.scalar("ownerValid", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant startsAt() {
        return cursor.scalar("startsAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String timezone() {
        return cursor.scalar("timezone", LeafType.STRING);
    }
}
