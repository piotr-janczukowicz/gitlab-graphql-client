package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiDomainSettingsInstanceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAiDomainSettingsInstanceUpdatePayloadSelectorImpl
        implements GitLabAiDomainSettingsInstanceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAiDomainSettingsInstanceUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> addedDomains() {
        return cursor.scalarList("addedDomains", LeafType.STRING);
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
    public List<String> removedDomains() {
        return cursor.scalarList("removedDomains", LeafType.STRING);
    }
}
