package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabSecondarySecurityFeatureSelector {

    String configurationText();

    String description();

    String name();

    String type();
}
