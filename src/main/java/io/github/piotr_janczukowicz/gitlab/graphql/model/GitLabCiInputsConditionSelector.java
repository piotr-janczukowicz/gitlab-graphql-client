package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiInputsConditionSelector {

    <R extends @Nullable Object> List<R> children(Function<GitLabCiInputsConditionSelector, R> selection);

    @Nullable String field();

    String operator();

    @Nullable GitLabCiInputsValue value();
}
