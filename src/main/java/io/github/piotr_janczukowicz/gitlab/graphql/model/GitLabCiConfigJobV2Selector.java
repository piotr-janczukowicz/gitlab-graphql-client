package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiConfigJobV2Selector {

    List<String> afterScript();

    @Nullable Boolean allowFailure();

    List<String> beforeScript();

    @Nullable String environment();

    <R extends @Nullable Object> @Nullable R except(Function<GitLabCiConfigJobRestrictionSelector, R> selection);

    @Nullable String groupName();

    @Nullable String name();

    <R extends @Nullable Object> List<R> needs(Function<GitLabCiConfigNeedSelector, R> selection);

    <R extends @Nullable Object> @Nullable R only(Function<GitLabCiConfigJobRestrictionSelector, R> selection);

    List<String> script();

    @Nullable String stage();

    List<String> tags();

    @Nullable String when();
}
