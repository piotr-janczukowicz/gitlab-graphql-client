package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAchievementSelectorImpl implements GitLabUserAchievementSelector {

    private final Cursor cursor;

    GitLabUserAchievementSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R achievement(final Function<GitLabAchievementSelector, R> selection) {
        return cursor.requiredObject("achievement", child -> selection.apply(new GitLabAchievementSelectorImpl(child)));
    }

    @Override
    public @Nullable String awardMessage() {
        return cursor.scalar("awardMessage", LeafType.STRING);
    }

    @Override
    public @Nullable String awardMessageHtml() {
        return cursor.scalar("awardMessageHtml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R awardedByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("awardedByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer priority() {
        return cursor.scalar("priority", LeafType.INT);
    }

    @Override
    public @Nullable Instant revokedAt() {
        return cursor.scalar("revokedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R revokedByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("revokedByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public boolean showOnProfile() {
        return cursor.requiredScalar("showOnProfile", LeafType.BOOLEAN);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
