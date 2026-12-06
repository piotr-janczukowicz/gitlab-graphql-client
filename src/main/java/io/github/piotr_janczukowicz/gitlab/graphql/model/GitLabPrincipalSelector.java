package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPrincipalSelector {

    String id();

    GitLabPrincipalType type();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String userRoleId();
}
