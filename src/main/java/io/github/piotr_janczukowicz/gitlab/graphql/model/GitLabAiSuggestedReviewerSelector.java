package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiSuggestedReviewerSelector {

    <R extends @Nullable Object> @Nullable R approvalRule(Function<GitLabApprovalRuleSelector, R> selection);

    Instant createdAt();

    String id();

    @Nullable String reason();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
