package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabIntegerExpressionSelector {

    String field();

    String operator();

    int value();
}
