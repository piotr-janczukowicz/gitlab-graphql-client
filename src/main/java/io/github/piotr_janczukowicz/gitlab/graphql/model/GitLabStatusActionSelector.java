package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public interface GitLabStatusActionSelector {

    @Nullable String buttonTitle();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String confirmationMessage();

    @Nullable String icon();

    String id();

    @Nullable String method();

    @Nullable String path();

    @Nullable String title();
}
