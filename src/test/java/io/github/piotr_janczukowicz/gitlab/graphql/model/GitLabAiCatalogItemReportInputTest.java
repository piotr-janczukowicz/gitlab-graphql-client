package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogItemReportInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogItemReportInputBuilder builder = GitLabAiCatalogItemReportInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogItemReportInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenReasonIsNull() {
        final GitLabAiCatalogItemReportInputBuilder builder = GitLabAiCatalogItemReportInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogItemReportInput())
                .reason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reason");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogItemReportInput input = GitLabAiCatalogItemReportInputBuilder.builder()
                .id("x")
                .reason(GitLabAiCatalogItemReportReason.IMMEDIATE_SECURITY_THREAT)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("reason", "IMMEDIATE_SECURITY_THREAT"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogItemReportInput input = GitLabAiCatalogItemReportInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .reason(GitLabAiCatalogItemReportReason.IMMEDIATE_SECURITY_THREAT)
                .body("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("reason", "IMMEDIATE_SECURITY_THREAT"),
                        entry("body", "x"));
    }
}
