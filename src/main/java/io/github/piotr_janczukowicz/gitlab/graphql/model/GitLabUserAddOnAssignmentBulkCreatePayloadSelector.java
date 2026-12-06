package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserAddOnAssignmentBulkCreatePayloadSelector {

    <R extends @Nullable Object> @Nullable R addOnPurchase(Function<GitLabAddOnPurchaseSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> Connection<R> users(Paging paging, Function<GitLabAddOnUserSelector, R> selection);
}
