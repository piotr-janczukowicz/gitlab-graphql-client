package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryTagDetailsSelector {

    @Nullable Instant createdAt();

    @Nullable String digest();

    String location();

    <R extends @Nullable Object> List<R> manifests(
            Function<GitLabContainerRepositoryImageManifestSelector, R> selection);

    @Nullable String mediaType();

    String name();

    String path();

    <R extends @Nullable Object> @Nullable R platform(
            Function<GitLabContainerRepositoryImagePlatformSelector, R> selection);

    @Nullable Instant publishedAt();

    @Nullable BigInteger totalSize();
}
