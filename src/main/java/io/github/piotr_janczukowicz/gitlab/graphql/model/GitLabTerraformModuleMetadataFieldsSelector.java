package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataFieldsSelector {

    <R extends @Nullable Object> List<R> examples(Function<GitLabTerraformModuleMetadataExampleSelector, R> selection);

    <R extends @Nullable Object> R root(Function<GitLabTerraformModuleMetadataRootSelector, R> selection);

    <R extends @Nullable Object> List<R> submodules(
            Function<GitLabTerraformModuleMetadataSubmoduleSelector, R> selection);
}
