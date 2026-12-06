package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryImageManifestSelector {

    @Nullable String digest();

    @Nullable String mediaType();

    <R extends @Nullable Object> @Nullable R platform(
            Function<GitLabContainerRepositoryImagePlatformSelector, R> selection);

    @Nullable BigInteger size();
}
