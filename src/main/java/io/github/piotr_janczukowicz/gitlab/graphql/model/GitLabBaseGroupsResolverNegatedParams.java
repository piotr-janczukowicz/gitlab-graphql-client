package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBaseGroupsResolverNegatedParams(
        @Nullable List<String> ids) {
    public GitLabBaseGroupsResolverNegatedParams {
        ids = ListUtils.copy(ids);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("ids", ids).build();
    }
}
