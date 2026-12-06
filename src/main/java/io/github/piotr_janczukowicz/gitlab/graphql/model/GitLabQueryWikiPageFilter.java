package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryWikiPageFilter(
        @Nullable String slug,
        @Nullable String projectId,
        @Nullable String namespaceId) {}
