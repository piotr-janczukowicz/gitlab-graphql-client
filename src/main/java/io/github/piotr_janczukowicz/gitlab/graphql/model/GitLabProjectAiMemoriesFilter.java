package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectAiMemoriesFilter(@Nullable List<String> ids) {
    public GitLabProjectAiMemoriesFilter {
        ids = ListUtils.copy(ids);
    }
}
