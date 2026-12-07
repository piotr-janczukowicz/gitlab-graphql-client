package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariablesSecretsMigrationSelector {

    <R extends @Nullable Object> Connection<R> potentialSecrets(
            Paging paging, Function<GitLabCiVariableSecretsMigrationCandidateSelector, R> selection);

    GitLabCiVariablesSecretsMigrationScanStatus scanStatus();

    @Nullable Instant scannedAt();
}
