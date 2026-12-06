package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestLinkedWorkItemSelector {

    <R extends @Nullable Object> @Nullable R externalIssue(
            Function<GitLabMergeRequestExternalIssueSelector, R> selection);

    GitLabMergeRequestWorkItemLinkType linkType();

    <R extends @Nullable Object> @Nullable R workItem(Function<GitLabWorkItemSelector, R> selection);
}
