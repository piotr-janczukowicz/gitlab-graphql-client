package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDiffLineSelector {

    boolean canReceiveSuggestion();

    @Nullable String lineCode();

    @Nullable Integer newLine();

    @Nullable Integer oldLine();

    @Nullable String richText();

    @Nullable String text();

    @Nullable String type();
}
