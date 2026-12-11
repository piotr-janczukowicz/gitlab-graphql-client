package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeyAlgorithm;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSigningKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabArtifactCentralRpmSigningKeySelectorImpl implements GitLabArtifactCentralRpmSigningKeySelector {

    private final Cursor cursor;

    GitLabArtifactCentralRpmSigningKeySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabArtifactCentralRpmSigningKeyAlgorithm algorithm() {
        return cursor.requiredScalar(
                "algorithm",
                LeafType.ofEnum(
                        GitLabArtifactCentralRpmSigningKeyAlgorithm::of,
                        GitLabArtifactCentralRpmSigningKeyAlgorithm.RSA3072));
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

    @Override
    public String publicKey() {
        return cursor.requiredScalar("publicKey", LeafType.STRING);
    }

    @Override
    public int repositoriesCount() {
        return cursor.requiredScalar("repositoriesCount", LeafType.INT);
    }
}
