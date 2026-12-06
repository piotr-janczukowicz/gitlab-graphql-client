package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabIssuePermissionsSelector {

    boolean adminIssue();

    boolean adminIssueRelation();

    boolean cloneIssue();

    boolean createDesign();

    boolean createNote();

    boolean destroyDesign();

    boolean moveDesign();

    boolean moveIssue();

    boolean readDesign();

    boolean readIssue();

    boolean reopenIssue();

    boolean updateDesign();

    boolean updateIssue();
}
