package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionSchedulePolicyTestRunPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionSchedulePolicyTestRunPayloadSelectorImpl
        implements GitLabPipelineExecutionSchedulePolicyTestRunPayloadSelector {

    private final Cursor cursor;

    GitLabPipelineExecutionSchedulePolicyTestRunPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R testRun(
            final Function<GitLabPolicyScheduleTestRunSelector, R> selection) {
        return cursor.object("testRun", child -> selection.apply(new GitLabPolicyScheduleTestRunSelectorImpl(child)));
    }
}
