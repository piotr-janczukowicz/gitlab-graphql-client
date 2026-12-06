package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabEpicPermissionsSelector {

    boolean adminEpic();

    boolean adminEpicRelation();

    boolean awardEmoji();

    boolean createEpic();

    boolean createNote();

    boolean destroyEpic();

    boolean readEpic();

    boolean readEpicIid();

    boolean updateEpic();
}
