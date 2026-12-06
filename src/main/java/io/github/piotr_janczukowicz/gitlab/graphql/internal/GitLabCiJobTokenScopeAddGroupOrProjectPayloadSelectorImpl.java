package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAddGroupOrProjectPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeAllowlistEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopeTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenScopeAddGroupOrProjectPayloadSelectorImpl
        implements GitLabCiJobTokenScopeAddGroupOrProjectPayloadSelector {

    private final Cursor cursor;

    GitLabCiJobTokenScopeAddGroupOrProjectPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciJobTokenScope(
            final Function<GitLabCiJobTokenScopeTypeSelector, R> selection) {
        return cursor.object(
                "ciJobTokenScope", child -> selection.apply(new GitLabCiJobTokenScopeTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciJobTokenScopeAllowlistEntry(
            final Function<GitLabCiJobTokenScopeAllowlistEntrySelector, R> selection) {
        return cursor.object(
                "ciJobTokenScopeAllowlistEntry",
                child -> selection.apply(new GitLabCiJobTokenScopeAllowlistEntrySelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
