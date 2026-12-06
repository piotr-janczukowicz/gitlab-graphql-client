package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecretsManagerEnrollmentSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean beta();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);
}
