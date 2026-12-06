package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSnippetBlobSelector {

    boolean binary();

    @Nullable String externalStorage();

    @Nullable String mode();

    @Nullable String name();

    @Nullable String path();

    @Nullable String plainData();

    String rawPath();

    @Nullable String rawPlainData();

    boolean renderedAsText();

    @Nullable String richData();

    <R extends @Nullable Object> @Nullable R richViewer(Function<GitLabSnippetBlobViewerSelector, R> selection);

    <R extends @Nullable Object> R simpleViewer(Function<GitLabSnippetBlobViewerSelector, R> selection);

    int size();
}
