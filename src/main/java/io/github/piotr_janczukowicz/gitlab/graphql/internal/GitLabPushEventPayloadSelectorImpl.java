package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushEventCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushEventPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushEventRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPushEventPayloadSelectorImpl implements GitLabPushEventPayloadSelector {

    private final Cursor cursor;

    GitLabPushEventPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String action() {
        return cursor.requiredScalar("action", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R commit(final Function<GitLabPushEventCommitSelector, R> selection) {
        return cursor.requiredObject("commit", child -> selection.apply(new GitLabPushEventCommitSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R ref(final Function<GitLabPushEventRefSelector, R> selection) {
        return cursor.requiredObject("ref", child -> selection.apply(new GitLabPushEventRefSelectorImpl(child)));
    }
}
