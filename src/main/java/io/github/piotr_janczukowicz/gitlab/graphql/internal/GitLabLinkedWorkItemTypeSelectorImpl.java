package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLinkedWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLinkedWorkItemTypeSelectorImpl implements GitLabLinkedWorkItemTypeSelector {

    private final Cursor cursor;

    GitLabLinkedWorkItemTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant linkCreatedAt() {
        return cursor.requiredScalar("linkCreatedAt", LeafType.INSTANT);
    }

    @Override
    public String linkId() {
        return cursor.requiredScalar("linkId", LeafType.STRING);
    }

    @Override
    public String linkType() {
        return cursor.requiredScalar("linkType", LeafType.STRING);
    }

    @Override
    public Instant linkUpdatedAt() {
        return cursor.requiredScalar("linkUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public GitLabWorkItemState workItemState() {
        return cursor.requiredScalar(
                "workItemState", LeafType.ofEnum(GitLabWorkItemState::of, GitLabWorkItemState.OPEN));
    }
}
