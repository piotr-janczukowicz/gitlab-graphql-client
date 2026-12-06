package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestWorkItemRelationSelector {

    boolean fromMrDescription();

    String id();

    GitLabMergeRequestWorkItemLinkType linkType();

    <R extends @Nullable Object> @Nullable R workItem(Function<GitLabWorkItemSelector, R> selection);
}
