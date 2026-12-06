package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPipelineLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowPipelineLinkSelectorImpl implements GitLabDuoWorkflowPipelineLinkSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowPipelineLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public GitLabDuoWorkflowPipelineLinkType linkType() {
        return cursor.requiredScalar(
                "linkType",
                LeafType.ofEnum(GitLabDuoWorkflowPipelineLinkType::of, GitLabDuoWorkflowPipelineLinkType.SOURCE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workflow(final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("workflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }
}
