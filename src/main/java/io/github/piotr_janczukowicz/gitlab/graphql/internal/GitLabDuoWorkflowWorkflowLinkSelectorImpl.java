package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkflowLinkType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowWorkflowLinkSelectorImpl implements GitLabDuoWorkflowWorkflowLinkSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowWorkflowLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitLabDuoWorkflowWorkflowLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabDuoWorkflowWorkflowLinkType::of, GitLabDuoWorkflowWorkflowLinkType.SOURCE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R linkedWorkflow(
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("linkedWorkflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workflow(final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("workflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }
}
