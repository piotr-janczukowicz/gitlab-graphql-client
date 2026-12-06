package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabRequirementPermissionsSelector {

    boolean adminRequirement();

    boolean createRequirement();

    boolean destroyRequirement();

    boolean readRequirement();

    boolean updateRequirement();
}
