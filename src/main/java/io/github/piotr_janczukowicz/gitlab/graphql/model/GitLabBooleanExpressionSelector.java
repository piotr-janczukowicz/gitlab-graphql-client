package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabBooleanExpressionSelector {

    String field();

    String operator();

    boolean value();
}
