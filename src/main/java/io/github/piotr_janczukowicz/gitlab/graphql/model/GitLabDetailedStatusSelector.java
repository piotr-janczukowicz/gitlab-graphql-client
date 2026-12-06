package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDetailedStatusSelector {

    <R extends @Nullable Object> @Nullable R action(Function<GitLabStatusActionSelector, R> selection);

    @Nullable String deploymentDetailsPath();

    @Nullable String detailsPath();

    @Nullable String favicon();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.4")
    @Nullable String group();

    @Nullable Boolean hasDetails();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.4")
    @Nullable String icon();

    String id();

    @Nullable String label();

    @Nullable String name();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.4")
    @Nullable String text();

    @Nullable String tooltip();
}
