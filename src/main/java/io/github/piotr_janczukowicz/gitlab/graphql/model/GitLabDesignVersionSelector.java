package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignVersionSelector {

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> R designAtVersion(
            GitLabDesignVersionDesignAtVersionFilter filter, Function<GitLabDesignAtVersionSelector, R> selection);

    <R extends @Nullable Object> R designAtVersion(Function<GitLabDesignAtVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> designs(Paging paging, Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> Connection<R> designsAtVersion(
            Paging paging,
            GitLabDesignVersionDesignsAtVersionFilter filter,
            Function<GitLabDesignAtVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> designsAtVersion(
            Paging paging, Function<GitLabDesignAtVersionSelector, R> selection);

    String id();

    String sha();
}
