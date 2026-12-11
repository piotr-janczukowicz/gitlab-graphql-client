package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariableSecretsMigrationCandidateSelector {

    @Nullable String defaultBranch();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> jobNames();

    <R extends @Nullable Object> List<R> reasons(Function<GitLabCiVariablePotentialSecretReasonSelector, R> selection);

    <R extends @Nullable Object> R variable(Function<GitLabCiProjectVariableSelector, R> selection);
}
