package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemRelationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestWorkItemRelationSelectorImpl implements GitLabMergeRequestWorkItemRelationSelector {

    private final Cursor cursor;

    GitLabMergeRequestWorkItemRelationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean fromMrDescription() {
        return cursor.requiredScalar("fromMrDescription", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabMergeRequestWorkItemLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabMergeRequestWorkItemLinkType::of, GitLabMergeRequestWorkItemLinkType.CLOSES));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }
}
