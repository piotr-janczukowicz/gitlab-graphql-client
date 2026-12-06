package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabQueryBlobSearchFilter(
        @Experimental @Nullable Integer chunkCount,
        @Experimental @Nullable Boolean excludeForks,
        @Experimental @Nullable String groupId,
        @Experimental @Nullable Boolean includeArchived,
        @Experimental @Nullable List<String> language,
        @Experimental @Nullable Integer page,
        @Experimental @Nullable Integer perPage,
        @Experimental @Nullable String projectId,
        @Experimental @Nullable Boolean regex,
        @Experimental @Nullable String repositoryRef) {
    public GitLabQueryBlobSearchFilter {
        language = ListUtils.copy(language);
    }
}
