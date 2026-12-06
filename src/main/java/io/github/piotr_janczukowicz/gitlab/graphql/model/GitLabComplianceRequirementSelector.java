package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceRequirementSelector {

    <R extends @Nullable Object> Connection<R> complianceRequirementsControls(
            Paging paging, Function<GitLabComplianceRequirementsControlSelector, R> selection);

    String description();

    <R extends @Nullable Object> @Nullable R framework(Function<GitLabComplianceFrameworkSelector, R> selection);

    String id();

    String name();
}
