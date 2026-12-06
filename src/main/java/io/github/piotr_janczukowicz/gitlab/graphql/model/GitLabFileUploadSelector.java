package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabFileUploadSelector {

    String id();

    String path();

    int size();
}
