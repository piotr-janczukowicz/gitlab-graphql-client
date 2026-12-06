package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallShiftSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallParticipantTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIncidentManagementOncallShiftSelectorImpl implements GitLabIncidentManagementOncallShiftSelector {

    private final Cursor cursor;

    GitLabIncidentManagementOncallShiftSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant endsAt() {
        return cursor.scalar("endsAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R participant(
            final Function<GitLabOncallParticipantTypeSelector, R> selection) {
        return cursor.object(
                "participant", child -> selection.apply(new GitLabOncallParticipantTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startsAt() {
        return cursor.scalar("startsAt", LeafType.INSTANT);
    }
}
