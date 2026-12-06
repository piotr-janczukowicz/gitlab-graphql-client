package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserMergeRequestInteractionSelector {

    <R extends @Nullable Object> List<R> applicableApprovalRules(Function<GitLabApprovalRuleSelector, R> selection);

    boolean approved();

    @Nullable Instant approvedAt();

    boolean canMerge();

    boolean canUpdate();

    @Nullable GitLabMergeRequestReviewState reviewState();

    boolean reviewed();

    @Nullable Instant updatedAt();
}
