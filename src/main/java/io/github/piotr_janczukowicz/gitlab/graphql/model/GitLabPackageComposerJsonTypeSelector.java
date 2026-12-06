package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPackageComposerJsonTypeSelector {

    @Nullable String license();

    @Nullable String name();

    @Nullable String type();

    @Nullable String version();
}
