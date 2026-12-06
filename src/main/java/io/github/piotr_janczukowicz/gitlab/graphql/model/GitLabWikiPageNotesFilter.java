package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabWikiPageNotesFilter(@Nullable GitLabNotesFilterType filter) {}
