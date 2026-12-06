package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowMergeRequestLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowMergeRequestLinkSelectorImpl implements GitLabDuoWorkflowMergeRequestLinkSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowMergeRequestLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitLabDuoWorkflowMergeRequestLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(
                        GitLabDuoWorkflowMergeRequestLinkType::of, GitLabDuoWorkflowMergeRequestLinkType.SOURCE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workflow(final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("workflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }
}
