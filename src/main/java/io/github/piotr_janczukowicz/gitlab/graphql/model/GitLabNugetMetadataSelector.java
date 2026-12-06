package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabNugetMetadataSelector {

    @Nullable String iconUrl();

    String id();

    @Nullable String licenseUrl();

    @Nullable String projectUrl();
}
