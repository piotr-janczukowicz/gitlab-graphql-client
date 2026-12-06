package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabStringExpressionSelector {

    String field();

    String operator();

    String value();
}
