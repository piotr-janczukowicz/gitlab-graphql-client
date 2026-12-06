package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabExternalStatusCheckSelector {

    String externalUrl();

    boolean hmac();

    String id();

    String name();
}
