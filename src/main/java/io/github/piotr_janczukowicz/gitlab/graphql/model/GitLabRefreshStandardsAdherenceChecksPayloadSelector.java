package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRefreshStandardsAdherenceChecksPayloadSelector {

    <R extends @Nullable Object> @Nullable R adherenceChecksStatus(
            Function<GitLabStandardsAdherenceChecksStatusSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
