package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabNotePermissionsSelector {

    boolean adminNote();

    boolean awardEmoji();

    boolean createNote();

    boolean readNote();

    boolean repositionNote();

    boolean resolveNote();
}
