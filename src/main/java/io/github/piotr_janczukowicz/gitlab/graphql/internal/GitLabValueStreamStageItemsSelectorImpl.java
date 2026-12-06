package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageItemsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamStageItemsSelectorImpl implements GitLabValueStreamStageItemsSelector {

    private final Cursor cursor;

    GitLabValueStreamStageItemsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String duration() {
        return cursor.scalar("duration", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger durationInMilliseconds() {
        return cursor.scalar("durationInMilliseconds", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable Instant endEventTimestamp() {
        return cursor.scalar("endEventTimestamp", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R record(final Function<GitLabIssuableSelector, R> selection) {
        return cursor.object("record", child -> selection.apply(new GitLabIssuableSelectorImpl(child)));
    }
}
