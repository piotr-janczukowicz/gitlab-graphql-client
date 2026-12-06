package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiConfigStageV2Selector {

    <R extends @Nullable Object> List<R> groups(Function<GitLabCiConfigGroupV2Selector, R> selection);

    @Nullable String name();
}
