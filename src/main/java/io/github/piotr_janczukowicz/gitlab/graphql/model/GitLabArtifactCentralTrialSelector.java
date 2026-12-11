package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactCentralTrialSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R credits(Function<GitLabArtifactCentralTrialCreditsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable LocalDate expiresOn();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabArtifactCentralTrialNotEligibleReason notEligibleReason();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R offer(Function<GitLabArtifactCentralTrialOfferSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabArtifactCentralTrialState state();
}
