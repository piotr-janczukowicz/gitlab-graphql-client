package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMarkdownPathsSelector {

    @Nullable GitLabJson autocompleteSourcesPath(GitLabMarkdownPathsAutocompleteSourcesPathFilter filter);

    @Nullable GitLabJson autocompleteSourcesPath();

    @Nullable String markdownPreviewPath(GitLabMarkdownPathsMarkdownPreviewPathFilter filter);

    @Nullable String markdownPreviewPath();

    @Nullable String uploadsPath();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
