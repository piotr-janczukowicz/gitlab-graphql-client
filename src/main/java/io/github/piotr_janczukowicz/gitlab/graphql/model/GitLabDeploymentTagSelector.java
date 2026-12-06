package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDeploymentTagSelector {

    @Nullable String name();

    @Nullable String path();

    @Nullable String webPath();
}
