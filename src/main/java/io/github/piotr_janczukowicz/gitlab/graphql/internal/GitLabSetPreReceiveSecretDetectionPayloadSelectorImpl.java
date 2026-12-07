package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetPreReceiveSecretDetectionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetPreReceiveSecretDetectionPayloadSelectorImpl
        implements GitLabSetPreReceiveSecretDetectionPayloadSelector {

    private final Cursor cursor;

    GitLabSetPreReceiveSecretDetectionPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable Boolean preReceiveSecretDetectionEnabled() {
        return cursor.scalar("preReceiveSecretDetectionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean secretPushProtectionEnabled() {
        return cursor.scalar("secretPushProtectionEnabled", LeafType.BOOLEAN);
    }

    @Override
    public List<String> warnings() {
        return cursor.scalarList("warnings", LeafType.STRING);
    }
}
