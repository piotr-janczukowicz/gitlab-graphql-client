package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabJiraServiceSelector {

    @Nullable Boolean active();

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, GitLabJiraServiceProjectsFilter filter, Function<GitLabJiraProjectSelector, R> selection);

    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, Function<GitLabJiraProjectSelector, R> selection);

    @Nullable GitLabServiceType serviceType();

    @Nullable String type();
}
