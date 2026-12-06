package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomerRelationsOrganizationUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomerRelationsOrganizationUpdatePayloadSelectorImpl
        implements GitLabCustomerRelationsOrganizationUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabCustomerRelationsOrganizationUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R organization(
            final Function<GitLabCustomerRelationsOrganizationSelector, R> selection) {
        return cursor.requiredObject(
                "organization", child -> selection.apply(new GitLabCustomerRelationsOrganizationSelectorImpl(child)));
    }
}
