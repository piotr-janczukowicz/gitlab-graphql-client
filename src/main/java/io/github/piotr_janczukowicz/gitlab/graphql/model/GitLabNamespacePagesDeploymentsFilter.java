package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabNamespacePagesDeploymentsFilter(
        @Nullable Boolean active,
        @Nullable GitLabSort sort,
        @Nullable Boolean versioned) {}
