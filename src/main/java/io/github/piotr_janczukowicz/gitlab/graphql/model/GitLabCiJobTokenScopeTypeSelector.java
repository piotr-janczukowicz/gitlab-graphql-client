package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiJobTokenScopeTypeSelector {

    List<String> groupAllowlistAutopopulatedIds();

    <R extends @Nullable Object> Connection<R> groupsAllowlist(
            Paging paging, Function<GitLabCiJobTokenAccessibleGroupSelector, R> selection);

    int groupsAllowlistCount();

    <R extends @Nullable Object> Connection<R> inboundAllowlist(
            Paging paging, Function<GitLabCiJobTokenAccessibleProjectSelector, R> selection);

    List<String> inboundAllowlistAutopopulatedIds();

    int inboundAllowlistCount();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.0")
    <R extends @Nullable Object> Connection<R> outboundAllowlist(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    <R extends @Nullable Object> Connection<R> projects(Paging paging, Function<GitLabProjectSelector, R> selection);
}
