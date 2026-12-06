package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabHelmFileMetadataSelector {

    String channel();

    Instant createdAt();

    <R extends @Nullable Object> R metadata(Function<GitLabPackageHelmMetadataTypeSelector, R> selection);

    Instant updatedAt();
}
