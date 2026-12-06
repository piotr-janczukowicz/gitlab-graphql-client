package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiDedicatedHostedRunnerFiltersSelector {

    <R extends @Nullable Object> Connection<R> deletedRunners(
            Paging paging, Function<GitLabCiDeletedRunnerSelector, R> selection);

    <R extends @Nullable Object> Connection<R> runners(Paging paging, Function<GitLabCiRunnerSelector, R> selection);

    List<Integer> years();
}
