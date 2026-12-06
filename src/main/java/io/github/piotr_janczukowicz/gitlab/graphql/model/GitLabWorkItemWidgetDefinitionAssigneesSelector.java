package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabWorkItemWidgetDefinitionAssigneesSelector {

    boolean allowsMultipleAssignees();

    boolean canInviteMembers();

    GitLabWorkItemWidgetType type();
}
