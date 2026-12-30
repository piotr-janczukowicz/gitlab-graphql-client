package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiGovernanceSessionWorkflowLinkSelector {

    Instant createdAt();

    String id();

    GitLabDuoWorkflowWorkflowLinkType linkType();

    <R extends @Nullable Object> @Nullable R linkedSession(
            Function<GitLabAiGovernanceLinkedSessionSelector, R> selection);
}
