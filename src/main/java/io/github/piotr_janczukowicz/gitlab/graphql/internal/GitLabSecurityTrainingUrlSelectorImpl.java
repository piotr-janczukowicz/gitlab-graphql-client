package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrainingUrlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrainingUrlRequestStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityTrainingUrlSelectorImpl implements GitLabSecurityTrainingUrlSelector {

    private final Cursor cursor;

    GitLabSecurityTrainingUrlSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String identifier() {
        return cursor.scalar("identifier", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabTrainingUrlRequestStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabTrainingUrlRequestStatus::of, GitLabTrainingUrlRequestStatus.PENDING));
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
