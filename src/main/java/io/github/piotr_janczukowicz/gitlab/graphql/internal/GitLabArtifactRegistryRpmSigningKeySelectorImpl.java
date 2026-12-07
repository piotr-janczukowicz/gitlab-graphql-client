package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactRegistryRpmSigningKeySelectorImpl implements GitLabArtifactRegistryRpmSigningKeySelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRpmSigningKeySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabArtifactRegistryRpmSigningKeyAlgorithm algorithm() {
        return cursor.requiredScalar(
                "algorithm",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRpmSigningKeyAlgorithm::of,
                        GitLabArtifactRegistryRpmSigningKeyAlgorithm.RSA3072));
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("default", LeafType.BOOLEAN);
    }

    @Override
    public String fingerprint() {
        return cursor.requiredScalar("fingerprint", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
