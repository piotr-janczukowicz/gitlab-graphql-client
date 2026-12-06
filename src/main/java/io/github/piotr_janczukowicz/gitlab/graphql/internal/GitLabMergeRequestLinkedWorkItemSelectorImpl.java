package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestExternalIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestLinkedWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestLinkedWorkItemSelectorImpl implements GitLabMergeRequestLinkedWorkItemSelector {

    private final Cursor cursor;

    GitLabMergeRequestLinkedWorkItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R externalIssue(
            final Function<GitLabMergeRequestExternalIssueSelector, R> selection) {
        return cursor.object(
                "externalIssue", child -> selection.apply(new GitLabMergeRequestExternalIssueSelectorImpl(child)));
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
