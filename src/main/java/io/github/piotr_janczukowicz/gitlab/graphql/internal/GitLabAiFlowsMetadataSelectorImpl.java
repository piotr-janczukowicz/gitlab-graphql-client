package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowCapabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowsMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowsMetadataSelectorImpl implements GitLabAiFlowsMetadataSelector {

    private final Cursor cursor;

    GitLabAiFlowsMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> capabilities(
            final Function<GitLabAiFlowCapabilitySelector, R> selection) {
        return cursor.requiredList(
                "capabilities", child -> selection.apply(new GitLabAiFlowCapabilitySelectorImpl(child)));
    }
}
