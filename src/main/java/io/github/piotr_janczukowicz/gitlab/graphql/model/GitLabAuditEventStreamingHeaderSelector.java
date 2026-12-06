package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabAuditEventStreamingHeaderSelector {

    boolean active();

    String id();

    String key();

    String value();
}
