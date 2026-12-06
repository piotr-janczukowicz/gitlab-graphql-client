package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabControlExpressionSelector {

    <R extends @Nullable Object> R expression(Function<GitLabExpressionValueSelector, R> selection);

    String id();

    String name();
}
