package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiStageSelector {

    <R extends @Nullable Object> @Nullable R detailedStatus(Function<GitLabDetailedStatusSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabCiGroupSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> jobs(Paging paging, Function<GitLabCiJobSelector, R> selection);

    @Nullable String name();

    @Nullable String status();
}
