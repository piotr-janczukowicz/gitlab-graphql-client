package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabVulnerablePackageSelector {

    @Nullable String name();

    @Nullable String path();
}
