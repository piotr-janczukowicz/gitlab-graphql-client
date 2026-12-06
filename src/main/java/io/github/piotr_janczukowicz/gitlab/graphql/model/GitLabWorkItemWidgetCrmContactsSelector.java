package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetCrmContactsSelector {

    <R extends @Nullable Object> Connection<R> contacts(
            Paging paging, Function<GitLabCustomerRelationsContactSelector, R> selection);

    boolean contactsAvailable();

    @Nullable GitLabWorkItemWidgetType type();
}
