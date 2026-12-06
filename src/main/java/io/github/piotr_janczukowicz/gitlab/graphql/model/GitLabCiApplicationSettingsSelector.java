package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiApplicationSettingsSelector {

    @Nullable Boolean keepLatestArtifact();
}
