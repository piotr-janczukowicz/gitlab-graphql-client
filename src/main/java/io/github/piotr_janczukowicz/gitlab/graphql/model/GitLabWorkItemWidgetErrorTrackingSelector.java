package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetErrorTrackingSelector {

    @Nullable BigInteger identifier();

    <R extends @Nullable Object> Connection<R> stackTrace(
            Paging paging, Function<GitLabErrorTrackingStackTraceSelector, R> selection);

    @Nullable GitLabErrorTrackingStatus status();

    @Nullable GitLabWorkItemWidgetType type();
}
