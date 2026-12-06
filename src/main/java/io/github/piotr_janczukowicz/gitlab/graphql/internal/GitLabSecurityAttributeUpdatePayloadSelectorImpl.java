package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityAttributeUpdatePayloadSelectorImpl implements GitLabSecurityAttributeUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabSecurityAttributeUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R securityAttribute(
            final Function<GitLabSecurityAttributeSelector, R> selection) {
        return cursor.object(
                "securityAttribute", child -> selection.apply(new GitLabSecurityAttributeSelectorImpl(child)));
    }
}
