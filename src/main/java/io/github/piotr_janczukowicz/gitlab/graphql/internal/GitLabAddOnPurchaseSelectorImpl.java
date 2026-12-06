package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAddOnPurchaseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAddOnPurchaseSelectorImpl implements GitLabAddOnPurchaseSelector {

    private final Cursor cursor;

    GitLabAddOnPurchaseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int assignedQuantity() {
        return cursor.requiredScalar("assignedQuantity", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int purchasedQuantity() {
        return cursor.requiredScalar("purchasedQuantity", LeafType.INT);
    }
}
