package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeRequestSavedViewSelector {

    GitLabJson filters();

    String id();

    String name();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabMergeRequestSavedViewPermissionsSelector, R> selection);
}
