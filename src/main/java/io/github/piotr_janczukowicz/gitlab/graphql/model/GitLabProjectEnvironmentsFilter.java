package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectEnvironmentsFilter(
        @Nullable String name,
        @Nullable String search,
        @Nullable List<String> states,
        @Nullable String type) {
    public GitLabProjectEnvironmentsFilter {
        states = ListUtils.copy(states);
    }
}
