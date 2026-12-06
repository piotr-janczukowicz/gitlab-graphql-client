package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabSentryErrorStackTraceContextSelector {

    String code();

    int line();
}
