package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariablesSecretsMigrationItemSelector {

    @Nullable String branch();

    String environment();

    @Nullable GitLabCiVariablesSecretsMigrationFailureReason failureReason();

    String id();

    String secretName();

    GitLabCiVariablesSecretsMigrationItemState state();

    Instant updatedAt();

    String variableKey();

    GitLabCiVariableType variableType();
}
