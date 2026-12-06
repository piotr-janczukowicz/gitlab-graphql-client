package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataDependenciesSelector {

    <R extends @Nullable Object> List<R> modules(
            Function<GitLabTerraformModuleMetadataDependencySelector, R> selection);

    <R extends @Nullable Object> List<R> providers(
            Function<GitLabTerraformModuleMetadataDependencySelector, R> selection);
}
