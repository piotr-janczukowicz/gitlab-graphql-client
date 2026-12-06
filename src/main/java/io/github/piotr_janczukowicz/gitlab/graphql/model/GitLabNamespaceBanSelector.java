package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNamespaceBanSelector {

    String id();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);
}
