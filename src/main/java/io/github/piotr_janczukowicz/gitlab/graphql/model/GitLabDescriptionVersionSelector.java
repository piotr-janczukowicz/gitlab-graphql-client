package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDescriptionVersionSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.7")
    @Nullable Boolean canDelete();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.7")
    @Nullable String deletePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.7")
    @Nullable Boolean deleted();

    @Nullable String description();

    @Nullable String diff(GitLabDescriptionVersionDiffFilter filter);

    @Nullable String diff();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.7")
    @Nullable String diffPath();

    String id();
}
