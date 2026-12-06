package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomerRelationsContactUpdatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R contact(Function<GitLabCustomerRelationsContactSelector, R> selection);

    List<String> errors();
}
