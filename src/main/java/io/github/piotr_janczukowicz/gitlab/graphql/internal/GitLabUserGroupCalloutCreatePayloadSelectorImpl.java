package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserGroupCalloutCreatePayloadSelectorImpl implements GitLabUserGroupCalloutCreatePayloadSelector {

    private final Cursor cursor;

    GitLabUserGroupCalloutCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R userGroupCallout(
            final Function<GitLabUserGroupCalloutSelector, R> selection) {
        return cursor.requiredObject(
                "userGroupCallout", child -> selection.apply(new GitLabUserGroupCalloutSelectorImpl(child)));
    }
}
