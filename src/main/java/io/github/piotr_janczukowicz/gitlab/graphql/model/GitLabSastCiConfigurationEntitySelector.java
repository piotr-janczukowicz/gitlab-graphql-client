package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSastCiConfigurationEntitySelector {

    @Nullable String defaultValue();

    @Nullable String description();

    @Nullable String field();

    @Nullable String label();

    <R extends @Nullable Object> Connection<R> options(
            Paging paging, Function<GitLabSastCiConfigurationOptionsEntitySelector, R> selection);

    @Nullable GitLabSastUiComponentSize size();

    @Nullable String type();

    @Nullable String value();
}
