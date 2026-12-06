package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabProjectStatisticsRedirectSelector {

    String buildArtifacts();

    String containerRegistry();

    String packages();

    String repository();

    String snippets();

    String wiki();
}
