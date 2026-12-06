package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesArchiveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabVulnerabilitiesArchiveInputBuilder builder = GitLabVulnerabilitiesArchiveInputBuilder.builder(
                        ModelCatalogFixtures.vulnerabilitiesArchiveInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenDateIsNull() {
        final GitLabVulnerabilitiesArchiveInputBuilder builder = GitLabVulnerabilitiesArchiveInputBuilder.builder(
                        ModelCatalogFixtures.vulnerabilitiesArchiveInput())
                .date(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("date");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVulnerabilitiesArchiveInput input = GitLabVulnerabilitiesArchiveInputBuilder.builder()
                .projectId("x")
                .date(LocalDate.of(2024, 5, 1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"), entry("date", "2024-05-01"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVulnerabilitiesArchiveInput input = GitLabVulnerabilitiesArchiveInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .date(LocalDate.of(2024, 5, 1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectId", "x"), entry("date", "2024-05-01"));
    }
}
