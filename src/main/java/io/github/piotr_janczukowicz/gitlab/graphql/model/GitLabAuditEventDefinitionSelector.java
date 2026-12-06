package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAuditEventDefinitionSelector {

    String description();

    String featureCategory();

    @Nullable String introducedByIssue();

    @Nullable String introducedByMr();

    String milestone();

    String name();

    boolean savedToDatabase();

    boolean streamed();
}
