package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataDependencySelector {

    String name();

    @Nullable String source();

    @Nullable String version();
}
