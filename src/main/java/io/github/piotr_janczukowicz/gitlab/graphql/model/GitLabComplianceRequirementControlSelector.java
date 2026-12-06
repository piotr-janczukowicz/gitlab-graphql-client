package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceRequirementControlSelector {

    <R extends @Nullable Object> List<R> controlExpressions(Function<GitLabControlExpressionSelector, R> selection);
}
