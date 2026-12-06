package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPrometheusIntegrationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabPrometheusIntegrationUpdateInputBuilder builder =
                GitLabPrometheusIntegrationUpdateInputBuilder.builder(
                                ModelCatalogFixtures.prometheusIntegrationUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPrometheusIntegrationUpdateInput input =
                GitLabPrometheusIntegrationUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPrometheusIntegrationUpdateInput input = GitLabPrometheusIntegrationUpdateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .active(true)
                .payloadExample("x")
                .payloadAttributeMappings(List.of(GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                        .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                        .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                        .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                        .build()))
                .id("x")
                .apiUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("active", true),
                        entry("payloadExample", "x"),
                        entry(
                                "payloadAttributeMappings",
                                List.of(Map.ofEntries(
                                        entry("fieldName", "TITLE"),
                                        entry("path", List.of(GitLabPayloadAlertFieldPathSegment.of("text"))),
                                        entry("type", "ARRAY")))),
                        entry("id", "x"),
                        entry("apiUrl", "x"));
    }
}
