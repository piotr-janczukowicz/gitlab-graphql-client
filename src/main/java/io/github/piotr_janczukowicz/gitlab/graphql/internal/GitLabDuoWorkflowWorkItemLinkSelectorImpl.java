package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowWorkItemLinkSelectorImpl implements GitLabDuoWorkflowWorkItemLinkSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowWorkItemLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitLabDuoWorkflowWorkItemLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabDuoWorkflowWorkItemLinkType::of, GitLabDuoWorkflowWorkItemLinkType.SOURCE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItem(final Function<GitLabWorkItemSelector, R> selection) {
        return cursor.object("workItem", child -> selection.apply(new GitLabWorkItemSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workflow(final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("workflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }
}
