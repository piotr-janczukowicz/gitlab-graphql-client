package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabSlashCommandSelector {

    String description();

    String name();

    boolean shouldSubmit();
}
