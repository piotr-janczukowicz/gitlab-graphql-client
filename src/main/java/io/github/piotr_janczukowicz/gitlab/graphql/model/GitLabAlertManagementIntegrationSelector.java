package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementIntegrationSelector {

    @Nullable Boolean active();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.2")
    @Nullable String apiUrl();

    String id();

    @Nullable String name();

    @Nullable String token();

    GitLabAlertManagementIntegrationType type();

    @Nullable String url();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
