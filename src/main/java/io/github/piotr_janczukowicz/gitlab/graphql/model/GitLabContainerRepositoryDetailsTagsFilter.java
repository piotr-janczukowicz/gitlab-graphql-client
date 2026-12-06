package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabContainerRepositoryDetailsTagsFilter(
        @Nullable GitLabContainerRepositoryTagSort sort,
        @Nullable String name,
        @Nullable Boolean referrers,
        @Nullable String referrerType) {}
