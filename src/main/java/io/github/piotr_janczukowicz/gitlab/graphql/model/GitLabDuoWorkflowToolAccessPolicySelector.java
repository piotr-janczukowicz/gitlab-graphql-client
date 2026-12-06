package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowToolAccessPolicySelector {

    List<String> allow();

    List<String> ask();

    @Nullable Boolean ceiling();

    List<String> deny();

    <R extends @Nullable Object> List<R> firstPartyTools(
            Function<GitLabDuoWorkflowFirstPartyToolPermissionSelector, R> selection);

    List<String> promote();
}
