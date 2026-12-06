package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabCiConfigJobSelector {

    List<String> afterScript();

    @Nullable Boolean allowFailure();

    List<String> beforeScript();

    @Nullable String environment();

    <R extends @Nullable Object> @Nullable R except(Function<GitLabCiConfigJobRestrictionSelector, R> selection);

    @Nullable String groupName();

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> needs(Paging paging, Function<GitLabCiConfigNeedSelector, R> selection);

    <R extends @Nullable Object> @Nullable R only(Function<GitLabCiConfigJobRestrictionSelector, R> selection);

    List<String> script();

    @Nullable String stage();

    List<String> tags();

    @Nullable String when();
}
