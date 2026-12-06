package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabIssuableResourceLinkSelector {

    String id();

    <R extends @Nullable Object> R issue(Function<GitLabIssueSelector, R> selection);

    String link();

    @Nullable String linkText();

    GitLabIssuableResourceLinkType linkType();
}
