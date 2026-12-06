package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabDesignVersionDesignsAtVersionFilter(
        @Nullable List<String> filenames, @Nullable List<String> ids) {
    public GitLabDesignVersionDesignsAtVersionFilter {
        filenames = ListUtils.copy(filenames);
        ids = ListUtils.copy(ids);
    }
}
