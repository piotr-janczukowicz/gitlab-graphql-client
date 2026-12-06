package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectMergeTrainsFilter(
        @Nullable GitLabMergeTrainStatus status, @Nullable List<String> targetBranches) {
    public GitLabProjectMergeTrainsFilter {
        targetBranches = ListUtils.copy(targetBranches);
    }
}
