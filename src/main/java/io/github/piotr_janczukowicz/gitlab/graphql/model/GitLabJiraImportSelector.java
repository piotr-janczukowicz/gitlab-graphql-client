package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabJiraImportSelector {

    @Nullable Instant createdAt();

    int failedToImportCount();

    int importedIssuesCount();

    String jiraProjectKey();

    @Nullable Instant scheduledAt();

    <R extends @Nullable Object> @Nullable R scheduledBy(Function<GitLabUserCoreSelector, R> selection);

    int totalIssueCount();
}
