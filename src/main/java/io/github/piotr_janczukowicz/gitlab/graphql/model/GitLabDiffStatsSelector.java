package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabDiffStatsSelector {

    int additions();

    int deletions();

    String path();
}
