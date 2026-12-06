package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabIssueNotesFilter(@Nullable GitLabNotesFilterType filter) {}
