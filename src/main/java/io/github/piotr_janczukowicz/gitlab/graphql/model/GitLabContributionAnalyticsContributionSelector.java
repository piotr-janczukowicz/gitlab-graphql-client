package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContributionAnalyticsContributionSelector {

    @Nullable Integer issuesClosed();

    @Nullable Integer issuesCreated();

    @Nullable Integer mergeRequestsApproved();

    @Nullable Integer mergeRequestsClosed();

    @Nullable Integer mergeRequestsCreated();

    @Nullable Integer mergeRequestsMerged();

    @Nullable Integer repoPushed();

    @Nullable Integer totalEvents();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
