package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCustomFieldSelector {

    boolean active();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    GitLabCustomFieldType fieldType();

    String id();

    String name();

    <R extends @Nullable Object> List<R> selectOptions(Function<GitLabCustomFieldSelectOptionSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R updatedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> List<R> workItemTypes(Function<GitLabWorkItemTypeSelector, R> selection);
}
