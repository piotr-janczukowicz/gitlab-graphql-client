package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedReplyDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedReplySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSavedReplyDestroyPayloadSelectorImpl implements GitLabSavedReplyDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabSavedReplyDestroyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public <R extends @Nullable Object> @Nullable R savedReply(final Function<GitLabSavedReplySelector, R> selection) {
        return cursor.object("savedReply", child -> selection.apply(new GitLabSavedReplySelectorImpl(child)));
    }
}
