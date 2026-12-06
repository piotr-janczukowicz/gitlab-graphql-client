package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectDataTransferSelector {

    <R extends @Nullable Object> Connection<R> egressNodes(
            Paging paging, Function<GitLabEgressNodeSelector, R> selection);

    @Nullable BigInteger totalEgress();
}
