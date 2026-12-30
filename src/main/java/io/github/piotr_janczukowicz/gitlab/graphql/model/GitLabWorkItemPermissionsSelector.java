package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemPermissionsSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    boolean adminParentLink();

    boolean adminWorkItem();

    boolean adminWorkItemLink();

    @Nullable Boolean blockedWorkItems();

    boolean cloneWorkItem();

    boolean createNote();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createWorkItemDecision();

    boolean deleteWorkItem();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean generateWorkItemAgentPlan();

    boolean markNoteAsInternal();

    boolean moveWorkItem();

    boolean readWorkItem();

    boolean reportSpam();

    @SuppressWarnings("PMD.LinguisticNaming")
    boolean setWorkItemMetadata();

    boolean summarizeComments();

    boolean updateWorkItem();

    boolean updateWorkItemHierarchy();
}
