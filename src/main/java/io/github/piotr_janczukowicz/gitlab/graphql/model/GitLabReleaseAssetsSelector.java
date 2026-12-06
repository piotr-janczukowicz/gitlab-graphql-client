package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabReleaseAssetsSelector {

    @Nullable Integer count();

    <R extends @Nullable Object> Connection<R> links(
            Paging paging, Function<GitLabReleaseAssetLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sources(
            Paging paging, Function<GitLabReleaseSourceSelector, R> selection);
}
