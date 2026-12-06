package io.github.piotr_janczukowicz.gitlab.graphql.model;

@Deprecated
public interface GitLabAuditEventsStreamingInstanceHeaderSelector {

    boolean active();

    String id();

    String key();

    String value();
}
