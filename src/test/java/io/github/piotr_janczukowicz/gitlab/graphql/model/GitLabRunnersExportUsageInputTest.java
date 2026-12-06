package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnersExportUsageInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnersExportUsageInput input =
                GitLabRunnersExportUsageInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnersExportUsageInput input = GitLabRunnersExportUsageInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .runnerType(GitLabCiRunnerType.INSTANCE_TYPE)
                .fromDate(LocalDate.of(2024, 5, 1))
                .toDate(LocalDate.of(2024, 5, 1))
                .maxProjectCount(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("runnerType", "INSTANCE_TYPE"),
                        entry("fromDate", "2024-05-01"),
                        entry("toDate", "2024-05-01"),
                        entry("maxProjectCount", 1));
    }
}
