package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserAddOnAssignmentCreatePayloadSelector {

    <R extends @Nullable Object> @Nullable R addOnPurchase(Function<GitLabAddOnPurchaseSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabAddOnUserSelector, R> selection);
}
