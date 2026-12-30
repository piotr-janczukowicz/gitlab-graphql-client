package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectMinimalAccessSelector {

    @Nullable String avatarUrl();

    @Nullable String description();

    String fullPath();

    String id();

    String name();

    String nameWithNamespace();

    <R extends @Nullable Object> R userPermissions(Function<GitLabProjectPermissionsSelector, R> selection);

    @Nullable String webPath();

    @Nullable String webUrl();
}
