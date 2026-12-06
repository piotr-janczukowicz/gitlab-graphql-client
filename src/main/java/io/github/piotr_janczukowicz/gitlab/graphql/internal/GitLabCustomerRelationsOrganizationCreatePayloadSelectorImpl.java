package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomerRelationsOrganizationCreatePayloadSelectorImpl
        implements GitLabCustomerRelationsOrganizationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabCustomerRelationsOrganizationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R organization(
            final Function<GitLabCustomerRelationsOrganizationSelector, R> selection) {
        return cursor.object(
                "organization", child -> selection.apply(new GitLabCustomerRelationsOrganizationSelectorImpl(child)));
    }
}
