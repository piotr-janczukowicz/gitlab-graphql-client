package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityContextCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAscpSecurityContextCreatePayloadSelectorImpl
        implements GitLabAscpSecurityContextCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAscpSecurityContextCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R securityContext(
            final Function<GitLabAscpSecurityContextSelector, R> selection) {
        return cursor.object(
                "securityContext", child -> selection.apply(new GitLabAscpSecurityContextSelectorImpl(child)));
    }
}
