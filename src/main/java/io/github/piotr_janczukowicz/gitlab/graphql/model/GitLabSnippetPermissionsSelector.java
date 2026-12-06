package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabSnippetPermissionsSelector {

    boolean adminSnippet();

    boolean awardEmoji();

    boolean createNote();

    boolean deleteSnippet();

    boolean readSnippet();

    boolean reportSnippet();

    boolean updateSnippet();
}
