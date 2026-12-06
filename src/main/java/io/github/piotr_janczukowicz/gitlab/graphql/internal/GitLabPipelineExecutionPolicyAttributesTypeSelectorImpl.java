package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl
        implements GitLabPipelineExecutionPolicyAttributesTypeSelector {

    private final Cursor cursor;

    GitLabPipelineExecutionPolicyAttributesTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String policyBlobFilePath() {
        return cursor.requiredScalar("policyBlobFilePath", LeafType.STRING);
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
