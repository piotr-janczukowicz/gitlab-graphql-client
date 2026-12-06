package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectWikiPagesFilter(
        @Nullable GitLabWikiPageSort sort, @Nullable GitLabWikiPageFilter filter) {}
