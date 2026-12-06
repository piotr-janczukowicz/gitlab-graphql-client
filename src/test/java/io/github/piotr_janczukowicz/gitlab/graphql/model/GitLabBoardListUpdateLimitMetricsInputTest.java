package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardListUpdateLimitMetricsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenListIdIsNull() {
        final GitLabBoardListUpdateLimitMetricsInputBuilder builder =
                GitLabBoardListUpdateLimitMetricsInputBuilder.builder(
                                ModelCatalogFixtures.boardListUpdateLimitMetricsInput())
                        .listId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("listId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBoardListUpdateLimitMetricsInput input = GitLabBoardListUpdateLimitMetricsInputBuilder.builder()
                .listId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("listId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBoardListUpdateLimitMetricsInput input = GitLabBoardListUpdateLimitMetricsInputBuilder.builder()
                .clientMutationId("x")
                .listId("x")
                .limitMetric(GitLabListLimitMetric.ALL_METRICS)
                .maxIssueCount(1)
                .maxIssueWeight(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("listId", "x"),
                        entry("limitMetric", "all_metrics"),
                        entry("maxIssueCount", 1),
                        entry("maxIssueWeight", 1));
    }
}
