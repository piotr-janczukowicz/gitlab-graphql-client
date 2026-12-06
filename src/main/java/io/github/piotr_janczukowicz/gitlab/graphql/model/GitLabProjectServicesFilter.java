package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectServicesFilter(
        @Nullable Boolean active, @Nullable GitLabServiceType type) {}
