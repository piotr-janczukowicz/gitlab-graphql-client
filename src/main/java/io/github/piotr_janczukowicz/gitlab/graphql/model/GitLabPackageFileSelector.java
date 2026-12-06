package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageFileSelector {

    Instant createdAt();

    String downloadPath();

    @Nullable String fileMd5();

    <R extends @Nullable Object> @Nullable R fileMetadata(Function<GitLabPackageFileMetadataSelector, R> selection);

    String fileName();

    @Nullable String fileSha1();

    @Nullable String fileSha256();

    String id();

    String size();

    Instant updatedAt();
}
