package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiVariablesSecretsMigrationRunSelector {

    int createdCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> duoSessions(
            Function<GitLabCiVariablesSecretsMigrationDuoSessionSelector, R> selection);

    int failedCount();

    String id();

    <R extends @Nullable Object> Connection<R> items(
            Paging paging, Function<GitLabCiVariablesSecretsMigrationItemSelector, R> selection);

    GitLabCiVariablesSecretsMigrationRunState state();

    int waitingCount();
}
