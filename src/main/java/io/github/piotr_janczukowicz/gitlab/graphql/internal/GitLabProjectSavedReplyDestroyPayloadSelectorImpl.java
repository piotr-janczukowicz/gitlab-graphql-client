package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSavedReplyDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSavedReplySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSavedReplyDestroyPayloadSelectorImpl implements GitLabProjectSavedReplyDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabProjectSavedReplyDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R savedReply(
            final Function<GitLabProjectSavedReplySelector, R> selection) {
        return cursor.object("savedReply", child -> selection.apply(new GitLabProjectSavedReplySelectorImpl(child)));
    }
}
