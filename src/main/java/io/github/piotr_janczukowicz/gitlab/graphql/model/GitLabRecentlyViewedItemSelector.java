package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRecentlyViewedItemSelector {

    <R extends @Nullable Object> R item(Function<GitLabRecentlyViewedItemUnionSelector, R> selection);

    Instant viewedAt();
}
