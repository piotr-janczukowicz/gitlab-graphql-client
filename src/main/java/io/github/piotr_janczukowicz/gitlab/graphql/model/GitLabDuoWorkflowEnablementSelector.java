package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowEnablementSelector {

    <R extends @Nullable Object> List<R> checks(Function<GitLabDuoWorkflowEnablementCheckSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createDuoWorkflowForCiAllowed();

    boolean enabled();

    List<String> enabledFoundationalFlows();

    @Nullable Boolean foundationalFlowsEnabled();

    @Nullable Boolean remoteFlowsEnabled();
}
