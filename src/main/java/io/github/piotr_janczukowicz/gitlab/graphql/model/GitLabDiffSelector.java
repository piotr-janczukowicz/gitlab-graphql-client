package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDiffSelector {

    @Nullable String aMode();

    @Nullable String bMode();

    @Nullable String collapsed();

    @Nullable String deletedFile();

    @Nullable String diff();

    @Nullable String newFile();

    @Nullable String newPath();

    @Nullable String oldPath();

    @Nullable String renamedFile();

    @Nullable String tooLarge();
}
