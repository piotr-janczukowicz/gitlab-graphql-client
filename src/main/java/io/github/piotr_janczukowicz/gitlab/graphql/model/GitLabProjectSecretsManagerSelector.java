package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectSecretsManagerSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigration(
            Function<GitLabCiVariablesSecretsMigrationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigrationRun(
            Function<GitLabCiVariablesSecretsMigrationRunSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readOnly();

    @Nullable GitLabProjectSecretsManagerStatus status();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabProjectSecretsManagerPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabSecretsManagerWriteDenialReason writeDenialReason();
}
