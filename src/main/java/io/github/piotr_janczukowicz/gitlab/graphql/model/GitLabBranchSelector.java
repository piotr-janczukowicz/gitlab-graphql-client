package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBranchSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    String name();
}
