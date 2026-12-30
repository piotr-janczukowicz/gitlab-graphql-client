package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupMinimalAccessSelector {

    @Nullable String avatarUrl();

    String fullName();

    String fullPath();

    String id();

    String name();

    <R extends @Nullable Object> R userPermissions(Function<GitLabGroupPermissionsSelector, R> selection);

    @Nullable String webPath();

    @Nullable String webUrl();
}
