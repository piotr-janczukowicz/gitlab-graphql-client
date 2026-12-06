package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiToolRuleAccessSelector {

    @Nullable GitLabAiBackgroundToolPermission backgroundAccess();

    @Nullable GitLabAiToolPermission localAccess();

    @Nullable GitLabAiToolPermission webAccess();
}
