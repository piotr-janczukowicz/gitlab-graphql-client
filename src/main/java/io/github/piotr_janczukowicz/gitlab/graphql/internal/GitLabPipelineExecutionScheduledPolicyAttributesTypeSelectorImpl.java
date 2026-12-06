package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl
        implements GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector {

    private final Cursor cursor;

    GitLabPipelineExecutionScheduledPolicyAttributesTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String policyBlobFilePath() {
        return cursor.requiredScalar("policyBlobFilePath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer scheduleTimeWindowSeconds() {
        return cursor.scalar("scheduleTimeWindowSeconds", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public List<String> warnings() {
        return cursor.requiredScalarList("warnings", LeafType.STRING);
    }
}
