package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalAuditEventDestinationUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabExternalAuditEventDestinationUpdatePayloadSelectorImpl
        implements GitLabExternalAuditEventDestinationUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabExternalAuditEventDestinationUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R externalAuditEventDestination(
            final Function<GitLabExternalAuditEventDestinationSelector, R> selection) {
        return cursor.object(
                "externalAuditEventDestination",
                child -> selection.apply(new GitLabExternalAuditEventDestinationSelectorImpl(child)));
    }
}
