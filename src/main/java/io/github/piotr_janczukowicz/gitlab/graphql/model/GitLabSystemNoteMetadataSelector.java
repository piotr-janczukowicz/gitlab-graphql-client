package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSystemNoteMetadataSelector {

    @Nullable String action();

    boolean descriptionDiffAvailable();

    <R extends @Nullable Object> @Nullable R descriptionVersion(
            Function<GitLabDescriptionVersionSelector, R> selection);

    String id();
}
