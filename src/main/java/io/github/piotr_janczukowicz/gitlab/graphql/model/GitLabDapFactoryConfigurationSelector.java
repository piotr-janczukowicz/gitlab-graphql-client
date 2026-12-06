package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDapFactoryConfigurationSelector {

    <R extends @Nullable Object> R autoReview(Function<GitLabDapFactoryAutoReviewSelector, R> selection);

    @Nullable String content();

    @Nullable String defaultBranch();

    <R extends @Nullable Object> List<R> errors(Function<GitLabDapFactoryValidationMessageSelector, R> selection);

    boolean exists();

    @Nullable String lastCommitId();

    <R extends @Nullable Object> @Nullable R lastSync(Function<GitLabDapFactorySyncResultSelector, R> selection);

    String path();

    <R extends @Nullable Object> List<R> warnings(Function<GitLabDapFactoryValidationMessageSelector, R> selection);
}
