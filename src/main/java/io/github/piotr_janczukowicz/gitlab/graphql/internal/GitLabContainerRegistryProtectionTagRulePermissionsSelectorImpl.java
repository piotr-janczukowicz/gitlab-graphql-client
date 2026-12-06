package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryProtectionTagRulePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl
        implements GitLabContainerRegistryProtectionTagRulePermissionsSelector {

    private final Cursor cursor;

    GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean destroyContainerRegistryProtectionTagRule() {
        return cursor.requiredScalar("destroyContainerRegistryProtectionTagRule", LeafType.BOOLEAN);
    }
}
