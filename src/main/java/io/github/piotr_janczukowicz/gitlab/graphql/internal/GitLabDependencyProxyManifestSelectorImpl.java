package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabDependencyProxyManifestSelectorImpl implements GitLabDependencyProxyManifestSelector {

    private final Cursor cursor;

    GitLabDependencyProxyManifestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String digest() {
        return cursor.requiredScalar("digest", LeafType.STRING);
    }

    @Override
    public String fileName() {
        return cursor.requiredScalar("fileName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String imageName() {
        return cursor.requiredScalar("imageName", LeafType.STRING);
    }

    @Override
    public String size() {
        return cursor.requiredScalar("size", LeafType.STRING);
    }

    @Override
    public GitLabDependencyProxyManifestStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabDependencyProxyManifestStatus::of, GitLabDependencyProxyManifestStatus.DEFAULT));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
