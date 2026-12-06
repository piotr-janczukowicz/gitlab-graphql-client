package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupSecretsManagerSelector {

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readOnly();

    @Nullable GitLabGroupSecretsManagerStatus status();

    <R extends @Nullable Object> R userPermissions(Function<GitLabGroupSecretsManagerPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabSecretsManagerWriteDenialReason writeDenialReason();
}
