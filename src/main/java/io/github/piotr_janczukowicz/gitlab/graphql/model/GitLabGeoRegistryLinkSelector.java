package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabGeoRegistryLinkSelector {

    String path();

    String text();

    GitLabGeoRegistryLinkType type();
}
