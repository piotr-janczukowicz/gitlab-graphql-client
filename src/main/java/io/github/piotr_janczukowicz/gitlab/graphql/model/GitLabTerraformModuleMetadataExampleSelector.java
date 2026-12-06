package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformModuleMetadataExampleSelector {

    <R extends @Nullable Object> List<R> inputs(Function<GitLabTerraformModuleMetadataInputSelector, R> selection);

    String name();

    <R extends @Nullable Object> List<R> outputs(Function<GitLabTerraformModuleMetadataOutputSelector, R> selection);

    @Nullable String readme();

    @Nullable String readmeHtml();
}
