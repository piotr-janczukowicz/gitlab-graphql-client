package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabGroupMemberPermissionsSelector {

    boolean createCustomEmoji();

    boolean createProjects();

    boolean readGroup();

    boolean removeGroup();

    boolean viewEditPage();
}
