package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabVulnerableDependencySelector {

    <R extends @Nullable Object> @Nullable R packageValue(Function<GitLabVulnerablePackageSelector, R> selection);

    @Nullable String version();
}
