package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMlCandidateMetadataSelector {

    String id();

    @Nullable String name();

    String value();
}
