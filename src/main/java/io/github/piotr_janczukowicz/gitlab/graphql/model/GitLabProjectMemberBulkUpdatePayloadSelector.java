package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectMemberBulkUpdatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> projectMembers(Function<GitLabProjectMemberSelector, R> selection);

    <R extends @Nullable Object> Connection<R> queuedMemberApprovals(
            Paging paging, Function<GitLabMemberApprovalSelector, R> selection);
}
