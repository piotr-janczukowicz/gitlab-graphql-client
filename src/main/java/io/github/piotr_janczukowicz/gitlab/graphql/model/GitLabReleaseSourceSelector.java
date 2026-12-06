package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabReleaseSourceSelector {

    @Nullable String format();

    @Nullable String url();
}
