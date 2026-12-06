package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiInputsRuleSelector {

    <R extends @Nullable Object> @Nullable R conditionTree(Function<GitLabCiInputsConditionSelector, R> selection);

    @Nullable GitLabCiInputsValue defaultValue();

    @Nullable String ifValue();

    List<GitLabCiInputsValue> options();
}
