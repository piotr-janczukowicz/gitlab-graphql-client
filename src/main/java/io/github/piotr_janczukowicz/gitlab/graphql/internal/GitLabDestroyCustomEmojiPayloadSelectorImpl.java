package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDestroyCustomEmojiPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDestroyCustomEmojiPayloadSelectorImpl implements GitLabDestroyCustomEmojiPayloadSelector {

    private final Cursor cursor;

    GitLabDestroyCustomEmojiPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customEmoji(
            final Function<GitLabCustomEmojiSelector, R> selection) {
        return cursor.object("customEmoji", child -> selection.apply(new GitLabCustomEmojiSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
