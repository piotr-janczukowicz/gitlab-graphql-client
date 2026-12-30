package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAccessTokenPermissionSelector {

    String action();

    List<GitLabPermissionBoundary> boundaries();

    String category();

    String categoryName();

    boolean deprecated();

    String description();

    String name();

    List<String> replacedBy();

    String resource();

    String resourceDescription();

    String resourceName();
}
