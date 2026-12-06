package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailParticipantTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabEmailParticipantTypeSelectorImpl implements GitLabEmailParticipantTypeSelector {

    private final Cursor cursor;

    GitLabEmailParticipantTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String email() {
        return cursor.requiredScalar("email", LeafType.STRING);
    }
}
