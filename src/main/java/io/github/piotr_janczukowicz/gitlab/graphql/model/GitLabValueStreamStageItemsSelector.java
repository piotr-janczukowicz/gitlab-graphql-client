package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabValueStreamStageItemsSelector {

    @Nullable String duration();

    @Nullable BigInteger durationInMilliseconds();

    @Nullable Instant endEventTimestamp();

    <R extends @Nullable Object> @Nullable R record(Function<GitLabIssuableSelector, R> selection);
}
