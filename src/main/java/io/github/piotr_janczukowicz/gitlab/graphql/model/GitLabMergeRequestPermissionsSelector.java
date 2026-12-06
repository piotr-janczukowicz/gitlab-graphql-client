package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabMergeRequestPermissionsSelector {

    boolean adminMergeRequest();

    boolean canApprove();

    boolean canMerge();

    boolean cherryPickOnCurrentMergeRequest();

    boolean createNote();

    boolean pushToSourceBranch();

    boolean readMergeRequest();

    boolean removeSourceBranch();

    boolean revertOnCurrentMergeRequest();

    boolean updateMergeRequest();
}
