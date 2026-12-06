package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiInputsSpecSelector {

    @Nullable GitLabCiInputsValue defaultValue();

    @Nullable String description();

    String name();

    @Nullable GitLabCiInputsValue options();

    @Nullable String regex();

    boolean required();

    <R extends @Nullable Object> List<R> rules(Function<GitLabCiInputsRuleSelector, R> selection);

    GitLabCiInputsType type();
}
