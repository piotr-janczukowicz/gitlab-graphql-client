package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabDiffStatsSummarySelector {

    int additions();

    int changes();

    int deletions();

    int fileCount();
}
