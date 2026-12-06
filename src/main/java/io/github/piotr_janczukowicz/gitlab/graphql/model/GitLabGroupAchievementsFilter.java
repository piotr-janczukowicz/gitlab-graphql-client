package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupAchievementsFilter(@Nullable List<String> ids) {
    public GitLabGroupAchievementsFilter {
        ids = ListUtils.copy(ids);
    }
}
