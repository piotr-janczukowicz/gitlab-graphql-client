package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabFeatureFlagSelector {

    boolean active();

    String id();

    String name();

    String path();

    String reference();
}
