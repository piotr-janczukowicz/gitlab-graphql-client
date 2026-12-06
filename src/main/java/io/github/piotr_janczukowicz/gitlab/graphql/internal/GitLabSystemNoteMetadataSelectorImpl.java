package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSystemNoteMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSystemNoteMetadataSelectorImpl implements GitLabSystemNoteMetadataSelector {

    private final Cursor cursor;

    GitLabSystemNoteMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String action() {
        return cursor.scalar("action", LeafType.STRING);
    }

    @Override
    public boolean descriptionDiffAvailable() {
        return cursor.requiredScalar("descriptionDiffAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R descriptionVersion(
            final Function<GitLabDescriptionVersionSelector, R> selection) {
        return cursor.object(
                "descriptionVersion", child -> selection.apply(new GitLabDescriptionVersionSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
