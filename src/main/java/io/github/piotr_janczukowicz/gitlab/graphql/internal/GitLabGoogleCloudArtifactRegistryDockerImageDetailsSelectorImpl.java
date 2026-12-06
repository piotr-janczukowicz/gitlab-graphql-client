package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl
        implements GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelector {

    private final Cursor cursor;

    GitLabGoogleCloudArtifactRegistryDockerImageDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String artifactRegistryImageUrl() {
        return cursor.requiredScalar("artifactRegistryImageUrl", LeafType.STRING);
    }

    @Override
    public @Nullable Instant buildTime() {
        return cursor.scalar("buildTime", LeafType.INSTANT);
    }

    @Override
    public String digest() {
        return cursor.requiredScalar("digest", LeafType.STRING);
    }

    @Override
    public String image() {
        return cursor.requiredScalar("image", LeafType.STRING);
    }

    @Override
    public @Nullable String imageSizeBytes() {
        return cursor.scalar("imageSizeBytes", LeafType.STRING);
    }

    @Override
    public String location() {
        return cursor.requiredScalar("location", LeafType.STRING);
    }

    @Override
    public @Nullable String mediaType() {
        return cursor.scalar("mediaType", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String projectId() {
        return cursor.requiredScalar("projectId", LeafType.STRING);
    }

    @Override
    public String repository() {
        return cursor.requiredScalar("repository", LeafType.STRING);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updateTime() {
        return cursor.scalar("updateTime", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant uploadTime() {
        return cursor.scalar("uploadTime", LeafType.INSTANT);
    }

    @Override
    public String uri() {
        return cursor.requiredScalar("uri", LeafType.STRING);
    }
}
