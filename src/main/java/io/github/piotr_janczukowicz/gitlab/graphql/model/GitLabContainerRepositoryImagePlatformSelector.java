package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryImagePlatformSelector {

    @Nullable String architecture();

    @Nullable String os();

    @Nullable String osVersion();

    @Nullable String variant();
}
