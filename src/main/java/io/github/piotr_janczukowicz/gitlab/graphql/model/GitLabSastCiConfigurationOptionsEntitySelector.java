package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSastCiConfigurationOptionsEntitySelector {

    @Nullable String label();

    @Nullable String value();
}
