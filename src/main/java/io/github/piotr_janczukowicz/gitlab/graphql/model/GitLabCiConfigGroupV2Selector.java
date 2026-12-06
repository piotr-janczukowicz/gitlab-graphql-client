package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiConfigGroupV2Selector {

    <R extends @Nullable Object> List<R> jobs(Function<GitLabCiConfigJobV2Selector, R> selection);

    @Nullable String name();

    @Nullable Integer size();
}
