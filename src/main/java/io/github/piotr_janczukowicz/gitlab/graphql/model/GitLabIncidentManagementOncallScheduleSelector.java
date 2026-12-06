package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabIncidentManagementOncallScheduleSelector {

    @Nullable String description();

    String iid();

    String name();

    <R extends @Nullable Object> List<R> oncallUsers(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rotation(
            String id, Function<GitLabIncidentManagementOncallRotationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rotations(
            Paging paging, Function<GitLabIncidentManagementOncallRotationSelector, R> selection);

    String timezone();
}
