package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabGroupSecretsManagerPermissionsSelectorImpl implements GitLabGroupSecretsManagerPermissionsSelector {

    private final Cursor cursor;

    GitLabGroupSecretsManagerPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createSecrets() {
        return cursor.requiredScalar("createSecrets", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteSecrets() {
        return cursor.requiredScalar("deleteSecrets", LeafType.BOOLEAN);
    }

    @Override
    public boolean readMetadata() {
        return cursor.requiredScalar("readMetadata", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSecrets() {
        return cursor.requiredScalar("updateSecrets", LeafType.BOOLEAN);
    }
}
