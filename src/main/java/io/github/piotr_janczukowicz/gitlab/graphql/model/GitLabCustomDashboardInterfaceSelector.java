package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomDashboardInterfaceSelector {

    GitLabJson config();

    @Nullable Instant createdAt();

    @Nullable String description();

    String id();

    String name();

    @Nullable String slug();

    boolean system();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
