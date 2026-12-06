package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseEvidenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseEvidenceSelectorImpl implements GitLabReleaseEvidenceSelector {

    private final Cursor cursor;

    GitLabReleaseEvidenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant collectedAt() {
        return cursor.scalar("collectedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String filepath() {
        return cursor.scalar("filepath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String sha() {
        return cursor.scalar("sha", LeafType.STRING);
    }
}
