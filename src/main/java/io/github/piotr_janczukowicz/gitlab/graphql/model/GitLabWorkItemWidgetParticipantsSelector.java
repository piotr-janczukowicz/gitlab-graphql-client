package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetParticipantsSelector {

    <R extends @Nullable Object> Connection<R> participants(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
