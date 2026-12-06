package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomizableDashboardSelector {

    GitLabCustomizableDashboardCategory category();

    <R extends @Nullable Object> @Nullable R configurationProject(Function<GitLabProjectSelector, R> selection);

    @Nullable String description();

    List<String> errors();

    @Nullable GitLabJson filters();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabCustomizableDashboardGridHeight gridHeight();

    <R extends @Nullable Object> Connection<R> panels(
            Paging paging, Function<GitLabCustomizableDashboardPanelSelector, R> selection);

    String slug();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String status();

    @Nullable String title();

    boolean userDefined();
}
