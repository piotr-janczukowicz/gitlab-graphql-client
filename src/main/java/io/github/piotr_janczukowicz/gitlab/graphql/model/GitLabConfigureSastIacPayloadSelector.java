package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabConfigureSastIacPayloadSelector {

    @Nullable String branch();

    @Nullable String clientMutationId();

    List<String> errors();

    @Nullable String successPath();
}
