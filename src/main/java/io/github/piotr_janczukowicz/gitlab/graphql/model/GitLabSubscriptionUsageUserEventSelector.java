package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSubscriptionUsageUserEventSelector {

    @Nullable Boolean billable();

    @Nullable Double creditsUsed();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.6")
    @Nullable String eventType();

    @Nullable String flowType();

    <R extends @Nullable Object> @Nullable R location(
            Function<GitLabSubscriptionUsageEventLocationSelector, R> selection);

    @Nullable String locationId();

    @Nullable String sessionLink();

    @Nullable String skipReason();

    @Nullable Instant timestamp();
}
