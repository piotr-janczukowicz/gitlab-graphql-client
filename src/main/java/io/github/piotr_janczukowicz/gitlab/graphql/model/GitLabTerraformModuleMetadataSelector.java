package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataSelector {

    Instant createdAt();

    <R extends @Nullable Object> R fields(Function<GitLabTerraformModuleMetadataFieldsSelector, R> selection);

    String id();

    Instant updatedAt();
}
