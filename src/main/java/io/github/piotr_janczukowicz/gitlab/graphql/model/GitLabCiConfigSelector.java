package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabCiConfigSelector {

    List<String> errors();

    <R extends @Nullable Object> List<R> includes(Function<GitLabCiConfigIncludeSelector, R> selection);

    @Nullable String mergedYaml();

    <R extends @Nullable Object> Connection<R> stages(
            Paging paging, Function<GitLabCiConfigStageSelector, R> selection);

    @Nullable GitLabCiConfigStatus status();

    List<String> warnings();
}
