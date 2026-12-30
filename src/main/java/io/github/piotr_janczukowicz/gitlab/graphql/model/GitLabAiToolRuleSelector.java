package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiToolRuleSelector {

    GitLabAiToolActionType actionType();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiBackgroundToolPermission backgroundAccess();

    String category();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R configuredAccess(Function<GitLabAiToolRuleAccessSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R defaultAccess(Function<GitLabAiToolRuleAccessSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabAiToolPermission externalSurfaceAccess();

    String id();

    @Nullable GitLabAiToolPermission localAccess();

    String name();

    GitLabAiToolSource source();

    @Nullable GitLabAiToolPermission webAccess();
}
