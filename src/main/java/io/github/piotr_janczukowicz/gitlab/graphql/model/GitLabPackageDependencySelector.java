package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPackageDependencySelector {

    String id();

    String name();

    String versionPattern();
}
