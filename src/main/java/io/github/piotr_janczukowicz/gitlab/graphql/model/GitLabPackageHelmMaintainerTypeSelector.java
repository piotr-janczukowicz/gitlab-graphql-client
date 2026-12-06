package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPackageHelmMaintainerTypeSelector {

    @Nullable String email();

    @Nullable String name();

    @Nullable String url();
}
