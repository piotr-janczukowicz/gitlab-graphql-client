package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNetworkPolicyEgressSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabNetworkPolicyEgressSelectorImpl implements GitLabNetworkPolicyEgressSelector {

    private final Cursor cursor;

    GitLabNetworkPolicyEgressSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String allow() {
        return cursor.requiredScalar("allow", LeafType.STRING);
    }

    @Override
    public List<String> except() {
        return cursor.scalarList("except", LeafType.STRING);
    }
}
