package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageDependencyLinkSelector {

    <R extends @Nullable Object> @Nullable R dependency(Function<GitLabPackageDependencySelector, R> selection);

    GitLabPackageDependencyType dependencyType();

    String id();

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabDependencyLinkMetadataSelector, R> selection);
}
