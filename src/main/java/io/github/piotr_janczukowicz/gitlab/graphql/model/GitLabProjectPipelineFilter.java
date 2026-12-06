package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectPipelineFilter(
        @Nullable String id, @Nullable String iid, @Nullable String sha) {}
