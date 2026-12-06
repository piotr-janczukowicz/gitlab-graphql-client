package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceSavedViewsFilter(
        @Nullable String id,
        @Nullable String search,
        @Nullable Boolean subscribedOnly,
        @Nullable GitLabWorkItemsSavedViewsSort sort) {}
