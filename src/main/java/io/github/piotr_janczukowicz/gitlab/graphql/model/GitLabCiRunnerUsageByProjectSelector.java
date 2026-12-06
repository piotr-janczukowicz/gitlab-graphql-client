package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiRunnerUsageByProjectSelector {

    BigInteger ciBuildCount();

    BigInteger ciDuration();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.5")
    BigInteger ciMinutesUsed();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);
}
