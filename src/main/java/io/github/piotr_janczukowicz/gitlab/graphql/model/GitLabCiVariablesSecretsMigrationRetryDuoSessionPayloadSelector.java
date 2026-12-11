package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R duoSession(
            Function<GitLabCiVariablesSecretsMigrationDuoSessionSelector, R> selection);

    List<String> errors();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabSecretsManagerWriteDenialReason reason();
}
