package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabTimeTrackingTimelogCategorySelector {

    @Nullable Boolean billable();

    @Nullable Double billingRate();

    @Nullable String color();

    Instant createdAt();

    @Nullable String description();

    String id();

    String name();

    Instant updatedAt();
}
