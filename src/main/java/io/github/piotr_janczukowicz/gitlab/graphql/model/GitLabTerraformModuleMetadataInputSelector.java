package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataInputSelector {

    @Nullable String defaultValue();

    @Nullable String description();

    String name();

    String type();
}
