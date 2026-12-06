package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabCveEnrichmentTypeSelector {

    String cve();

    double epssScore();

    boolean isKnownExploit();
}
