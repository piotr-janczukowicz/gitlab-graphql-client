package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSastCiConfigurationAnalyzersEntitySelector {

    @Nullable String description();

    @Nullable Boolean enabled();

    @Nullable String label();

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> variables(
            Paging paging, Function<GitLabSastCiConfigurationEntitySelector, R> selection);
}
