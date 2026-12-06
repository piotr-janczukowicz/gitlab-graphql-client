package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityAttributeCreatePayloadSelectorImpl implements GitLabSecurityAttributeCreatePayloadSelector {

    private final Cursor cursor;

    GitLabSecurityAttributeCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> securityAttributes(
            final Function<GitLabSecurityAttributeSelector, R> selection) {
        return cursor.list(
                "securityAttributes", child -> selection.apply(new GitLabSecurityAttributeSelectorImpl(child)));
    }
}
