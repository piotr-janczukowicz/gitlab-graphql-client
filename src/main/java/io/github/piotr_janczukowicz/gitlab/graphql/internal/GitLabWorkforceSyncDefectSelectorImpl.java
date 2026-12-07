package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSubjectKind;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabWorkforceSyncDefectSelectorImpl implements GitLabWorkforceSyncDefectSelector {

    private final Cursor cursor;

    GitLabWorkforceSyncDefectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String externalXid() {
        return cursor.scalar("externalXid", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabWorkforceSyncDefectReason reason() {
        return cursor.requiredScalar(
                "reason",
                LeafType.ofEnum(
                        GitLabWorkforceSyncDefectReason::of, GitLabWorkforceSyncDefectReason.MISSING_IDENTIFIER));
    }

    @Override
    public @Nullable String relatedXid() {
        return cursor.scalar("relatedXid", LeafType.STRING);
    }

    @Override
    public @Nullable Integer rowNumber() {
        return cursor.scalar("rowNumber", LeafType.INT);
    }

    @Override
    public GitLabWorkforceSyncDefectSubjectKind subjectKind() {
        return cursor.requiredScalar(
                "subjectKind",
                LeafType.ofEnum(GitLabWorkforceSyncDefectSubjectKind::of, GitLabWorkforceSyncDefectSubjectKind.PERSON));
    }
}
