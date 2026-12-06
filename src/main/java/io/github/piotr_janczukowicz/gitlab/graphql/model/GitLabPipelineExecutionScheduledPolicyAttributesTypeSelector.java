package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabPipelineExecutionScheduledPolicyAttributesTypeSelector {

    String policyBlobFilePath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer scheduleTimeWindowSeconds();

    <R extends @Nullable Object> R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    List<String> warnings();
}
