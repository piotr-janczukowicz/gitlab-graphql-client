package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitDataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCommitDataSelectorImpl implements GitLabCommitDataSelector {

    private final Cursor cursor;

    GitLabCommitDataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String ageMapClass() {
        return cursor.requiredScalar("ageMapClass", LeafType.STRING);
    }

    @Override
    public String authorAvatar() {
        return cursor.requiredScalar("authorAvatar", LeafType.STRING);
    }

    @Override
    public String commitAuthorLink() {
        return cursor.requiredScalar("commitAuthorLink", LeafType.STRING);
    }

    @Override
    public String commitLink() {
        return cursor.requiredScalar("commitLink", LeafType.STRING);
    }

    @Override
    public @Nullable String previousBlamePath() {
        return cursor.scalar("previousBlamePath", LeafType.STRING);
    }

    @Override
    public @Nullable String projectBlameLink() {
        return cursor.scalar("projectBlameLink", LeafType.STRING);
    }

    @Override
    public String timeAgoTooltip() {
        return cursor.requiredScalar("timeAgoTooltip", LeafType.STRING);
    }
}
