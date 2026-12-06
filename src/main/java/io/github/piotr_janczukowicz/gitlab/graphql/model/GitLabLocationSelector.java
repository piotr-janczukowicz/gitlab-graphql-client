package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabLocationSelector {

    <R extends @Nullable Object> List<R> ancestors(Function<GitLabAncestorTypeSelector, R> selection);

    @Nullable String blobPath();

    @Nullable String path();

    @Nullable Boolean topLevel();
}
