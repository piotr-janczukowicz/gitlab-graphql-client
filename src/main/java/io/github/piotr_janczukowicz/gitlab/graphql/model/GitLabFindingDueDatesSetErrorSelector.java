package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabFindingDueDatesSetErrorSelector {

    String code();

    @Nullable String findingUuid();

    String message();
}
