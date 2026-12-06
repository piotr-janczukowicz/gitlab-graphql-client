package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSnippetBlobViewerSelector {

    boolean collapsed();

    String fileType();

    boolean loadAsync();

    String loadingPartialName();

    @Nullable String renderError();

    boolean tooLarge();

    GitLabBlobViewersType type();
}
