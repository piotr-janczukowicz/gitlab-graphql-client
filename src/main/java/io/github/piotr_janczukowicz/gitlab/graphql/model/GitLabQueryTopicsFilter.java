package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public record GitLabQueryTopicsFilter(
        @Nullable String search, @Experimental @Nullable String organizationId) {}
