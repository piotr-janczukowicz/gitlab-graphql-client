package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceWorkItemDescriptionTemplatesFilter(
        @Deprecated(since = "17.9") @Nullable String name,
        @Deprecated(since = "17.8") @Nullable String search,
        @Nullable String nameSearch) {}
