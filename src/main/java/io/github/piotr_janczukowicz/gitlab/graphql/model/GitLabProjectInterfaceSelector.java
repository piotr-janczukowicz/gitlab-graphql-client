package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectInterfaceSelector {

    @Nullable String avatarUrl();

    @Nullable String description();

    @Nullable String fullPath();

    @Nullable String id();

    @Nullable String name();

    @Nullable String nameWithNamespace();

    <R extends @Nullable Object> @Nullable R userPermissions(Function<GitLabProjectPermissionsSelector, R> selection);

    @Nullable String webPath();

    @Nullable String webUrl();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
