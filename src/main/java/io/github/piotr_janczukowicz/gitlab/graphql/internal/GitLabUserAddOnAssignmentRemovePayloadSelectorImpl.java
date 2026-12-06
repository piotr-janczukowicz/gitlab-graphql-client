package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAddOnAssignmentRemovePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAddOnAssignmentRemovePayloadSelectorImpl
        implements GitLabUserAddOnAssignmentRemovePayloadSelector {

    private final Cursor cursor;

    GitLabUserAddOnAssignmentRemovePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R addOnPurchase(
            final Function<GitLabAddOnPurchaseSelector, R> selection) {
        return cursor.object("addOnPurchase", child -> selection.apply(new GitLabAddOnPurchaseSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabAddOnUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabAddOnUserSelectorImpl(child)));
    }
}
