package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDastPreScanVerificationSelector {

    <R extends @Nullable Object> List<R> preScanVerificationSteps(
            Function<GitLabDastPreScanVerificationStepSelector, R> selection);

    @Nullable GitLabDastPreScanVerificationStatus status();

    boolean valid();
}
