package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiConfigV2Selector {

    List<String> errors();

    <R extends @Nullable Object> List<R> includes(Function<GitLabCiConfigIncludeSelector, R> selection);

    @Nullable String mergedYaml();

    <R extends @Nullable Object> List<R> stages(Function<GitLabCiConfigStageV2Selector, R> selection);

    @Nullable GitLabCiConfigStatus status();

    List<String> warnings();
}
