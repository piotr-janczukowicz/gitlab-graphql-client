package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementIntegrationType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementIntegrationSelectorImpl implements GitLabAlertManagementIntegrationSelector {

    private final Cursor cursor;

    GitLabAlertManagementIntegrationSelectorImpl(final Cursor cursor) {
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

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabAlertManagementIntegrationSelector.class, type, selection);
    }
}
