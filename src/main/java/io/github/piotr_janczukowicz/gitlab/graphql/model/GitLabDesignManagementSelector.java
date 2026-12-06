package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignManagementSelector {

    <R extends @Nullable Object> @Nullable R designAtVersion(
            String id, Function<GitLabDesignAtVersionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R version(String id, Function<GitLabDesignVersionSelector, R> selection);
}
