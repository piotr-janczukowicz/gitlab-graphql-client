package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabCiConfigStageSelector {

    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, Function<GitLabCiConfigGroupSelector, R> selection);

    @Nullable String name();
}
