package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelDeployKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAccessLevelDeployKeySelectorImpl implements GitLabAccessLevelDeployKeySelector {

    private final Cursor cursor;

    GitLabAccessLevelDeployKeySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate expiresAt() {
        return cursor.scalar("expiresAt", LeafType.LOCAL_DATE);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabAccessLevelUserSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabAccessLevelUserSelectorImpl(child)));
    }
}
