package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowTriggerCreatePayloadSelectorImpl implements GitLabAiFlowTriggerCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAiFlowTriggerCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiFlowTrigger(
            final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.object("aiFlowTrigger", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAiFlowTriggerErrorReason errorReason() {
        return cursor.scalar(
                "errorReason",
                LeafType.ofEnum(
                        GitLabAiFlowTriggerErrorReason::of,
                        GitLabAiFlowTriggerErrorReason.INSUFFICIENT_SERVICE_ACCOUNT_ACCESS));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
