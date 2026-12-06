package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkItemAgentPlanQuestionSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean answered();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String discussionId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String noteId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R userPermissions(Function<GitLabNotePermissionsSelector, R> selection);
}
