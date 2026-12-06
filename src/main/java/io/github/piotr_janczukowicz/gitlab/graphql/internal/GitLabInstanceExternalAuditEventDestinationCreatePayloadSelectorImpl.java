package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceExternalAuditEventDestinationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabInstanceExternalAuditEventDestinationCreatePayloadSelectorImpl
        implements GitLabInstanceExternalAuditEventDestinationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabInstanceExternalAuditEventDestinationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R instanceExternalAuditEventDestination(
            final Function<GitLabInstanceExternalAuditEventDestinationSelector, R> selection) {
        return cursor.object(
                "instanceExternalAuditEventDestination",
                child -> selection.apply(new GitLabInstanceExternalAuditEventDestinationSelectorImpl(child)));
    }
}
