package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiTogglePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAwardEmojiTogglePayloadSelectorImpl implements GitLabAwardEmojiTogglePayloadSelector {

    private final Cursor cursor;

    GitLabAwardEmojiTogglePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R awardEmoji(final Function<GitLabAwardEmojiSelector, R> selection) {
        return cursor.object("awardEmoji", child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public boolean toggledOn() {
        return cursor.requiredScalar("toggledOn", LeafType.BOOLEAN);
    }
}
