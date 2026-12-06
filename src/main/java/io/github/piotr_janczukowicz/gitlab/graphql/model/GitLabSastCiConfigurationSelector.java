package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSastCiConfigurationSelector {

    <R extends @Nullable Object> Connection<R> analyzers(
            Paging paging, Function<GitLabSastCiConfigurationAnalyzersEntitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> global(
            Paging paging, Function<GitLabSastCiConfigurationEntitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipeline(
            Paging paging, Function<GitLabSastCiConfigurationEntitySelector, R> selection);
}
