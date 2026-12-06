package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestResourceLabelEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceLabelEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestResourceLabelEventSelectorImpl implements GitLabMergeRequestResourceLabelEventSelector {

    private final Cursor cursor;

    GitLabMergeRequestResourceLabelEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabResourceLabelEventAction action() {
        return cursor.requiredScalar(
                "action", LeafType.ofEnum(GitLabResourceLabelEventAction::of, GitLabResourceLabelEventAction.ADD));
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
    public <R extends @Nullable Object> @Nullable R label(final Function<GitLabLabelSelector, R> selection) {
        return cursor.object("label", child -> selection.apply(new GitLabLabelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
