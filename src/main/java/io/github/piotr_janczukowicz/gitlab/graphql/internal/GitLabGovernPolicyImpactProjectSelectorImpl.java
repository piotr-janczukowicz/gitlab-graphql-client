package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabGovernPolicyImpactProjectSelectorImpl implements GitLabGovernPolicyImpactProjectSelector {

    private final Cursor cursor;

    GitLabGovernPolicyImpactProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String fullPath() {
        return cursor.requiredScalar("fullPath", LeafType.STRING);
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
    public String webPath() {
        return cursor.requiredScalar("webPath", LeafType.STRING);
    }

    @Override
    public String webUrl() {
        return cursor.requiredScalar("webUrl", LeafType.STRING);
    }
}
