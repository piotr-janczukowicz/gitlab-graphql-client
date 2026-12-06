package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementHttpIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertMappingFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementHttpIntegrationSelectorImpl implements GitLabAlertManagementHttpIntegrationSelector {

    private final Cursor cursor;

    GitLabAlertManagementHttpIntegrationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Deprecated(since = "18.2")
    @Override
    public @Nullable String apiUrl() {
        return cursor.scalar("apiUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> payloadAlertFields(
            final Function<GitLabAlertManagementPayloadAlertFieldSelector, R> selection) {
        return cursor.list(
                "payloadAlertFields",
                child -> selection.apply(new GitLabAlertManagementPayloadAlertFieldSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> payloadAttributeMappings(
            final Function<GitLabAlertManagementPayloadAlertMappingFieldSelector, R> selection) {
        return cursor.list(
                "payloadAttributeMappings",
                child -> selection.apply(new GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl(child)));
    }

    @Override
    public @Nullable String payloadExample() {
        return cursor.scalar("payloadExample", LeafType.STRING);
    }

    @Override
    public @Nullable String token() {
        return cursor.scalar("token", LeafType.STRING);
    }

    @Override
    public GitLabAlertManagementIntegrationType type() {
        return cursor.requiredScalar(
                "type",
                LeafType.ofEnum(
                        GitLabAlertManagementIntegrationType::of, GitLabAlertManagementIntegrationType.PROMETHEUS));
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
