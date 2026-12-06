package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateCustomEmojiPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomEmojiSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCreateCustomEmojiPayloadSelectorImpl implements GitLabCreateCustomEmojiPayloadSelector {

    private final Cursor cursor;

    GitLabCreateCustomEmojiPayloadSelectorImpl(final Cursor cursor) {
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
