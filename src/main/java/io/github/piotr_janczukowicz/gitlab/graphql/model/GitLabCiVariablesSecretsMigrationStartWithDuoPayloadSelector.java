package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable GitLabCiVariablesSecretsMigrationStartErrorReason errorReason();

    List<String> errors();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabSecretsManagerWriteDenialReason reason();

    <R extends @Nullable Object> @Nullable R run(Function<GitLabCiVariablesSecretsMigrationRunSelector, R> selection);
}
