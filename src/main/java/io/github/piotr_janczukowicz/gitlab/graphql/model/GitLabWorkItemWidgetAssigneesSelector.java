package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetAssigneesSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.7")
    @Nullable Boolean allowsMultipleAssignees();

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.7")
    boolean canInviteMembers();

    @Nullable GitLabWorkItemWidgetType type();
}
