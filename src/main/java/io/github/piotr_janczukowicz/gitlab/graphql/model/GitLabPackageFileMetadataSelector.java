package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageFileMetadataSelector {

    Instant createdAt();

    Instant updatedAt();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
