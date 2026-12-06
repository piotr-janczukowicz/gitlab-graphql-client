package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAddOnAssignmentBulkRemovePayloadSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAddOnAssignmentBulkRemovePayloadSelectorImpl
        implements GitLabUserAddOnAssignmentBulkRemovePayloadSelector {

    private final Cursor cursor;

    GitLabUserAddOnAssignmentBulkRemovePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> Connection<R> users(
            final Paging paging, final Function<GitLabAddOnUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "users",
                child -> selection.apply(new GitLabAddOnUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
