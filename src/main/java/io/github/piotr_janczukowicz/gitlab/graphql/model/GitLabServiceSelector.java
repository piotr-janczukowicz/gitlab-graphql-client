package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabServiceSelector {

    @Nullable Boolean active();

    @Nullable GitLabServiceType serviceType();

    @Nullable String type();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
