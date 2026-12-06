package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabCvssTypeSelector {

    double baseScore();

    double overallScore();

    GitLabCvssSeverity severity();

    String vector();

    String vendor();

    double version();
}
