package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabWikiPagePermissionsSelector {

    boolean awardEmoji();

    boolean createNote();

    boolean markNoteAsInternal();

    boolean readWikiPage();
}
