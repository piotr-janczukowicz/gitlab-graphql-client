package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPrometheusIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrometheusIntegrationCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabPrometheusIntegrationCreatePayloadSelectorImpl
        implements GitLabPrometheusIntegrationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabPrometheusIntegrationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R integration(
            final Function<GitLabAlertManagementPrometheusIntegrationSelector, R> selection) {
        return cursor.object(
                "integration",
                child -> selection.apply(new GitLabAlertManagementPrometheusIntegrationSelectorImpl(child)));
    }
}
