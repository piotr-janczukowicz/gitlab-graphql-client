package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemPermissionsSelector {

    boolean adminParentLink();

    boolean adminWorkItem();

    boolean adminWorkItemLink();

    @Nullable Boolean blockedWorkItems();

    boolean cloneWorkItem();

    boolean createNote();

    boolean deleteWorkItem();

    boolean markNoteAsInternal();

    boolean moveWorkItem();

    boolean readWorkItem();

    boolean reportSpam();

    @SuppressWarnings("PMD.LinguisticNaming")
    boolean setWorkItemMetadata();

    boolean summarizeComments();

    boolean updateWorkItem();
}
