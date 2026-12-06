package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApproveDeploymentPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabApproveDeploymentPayloadSelectorImpl implements GitLabApproveDeploymentPayloadSelector {

    private final Cursor cursor;

    GitLabApproveDeploymentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deploymentApproval(
            final Function<GitLabDeploymentApprovalSelector, R> selection) {
        return cursor.object(
                "deploymentApproval", child -> selection.apply(new GitLabDeploymentApprovalSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
