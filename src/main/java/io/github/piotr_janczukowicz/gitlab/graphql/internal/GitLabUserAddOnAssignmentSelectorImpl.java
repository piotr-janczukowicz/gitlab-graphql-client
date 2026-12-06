package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAddOnAssignmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserAddOnAssignmentSelectorImpl implements GitLabUserAddOnAssignmentSelector {

    private final Cursor cursor;

    GitLabUserAddOnAssignmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R addOnPurchase(final Function<GitLabAddOnPurchaseSelector, R> selection) {
        return cursor.requiredObject(
                "addOnPurchase", child -> selection.apply(new GitLabAddOnPurchaseSelectorImpl(child)));
    }
}
