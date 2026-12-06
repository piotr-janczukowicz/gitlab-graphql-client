package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabJiraImportUsersPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> jiraUsers(Function<GitLabJiraUserSelector, R> selection);
}
