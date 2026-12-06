package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestApprovalStateSelector {

    @Nullable Boolean approvalRulesOverwritten();

    <R extends @Nullable Object> List<R> invalidApproversRules(Function<GitLabApprovalRuleSelector, R> selection);

    <R extends @Nullable Object> List<R> rules(Function<GitLabApprovalRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> suggestedApprovers(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);
}
