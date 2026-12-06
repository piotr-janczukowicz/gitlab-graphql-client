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
class GitLabPrometheusIntegrationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabPrometheusIntegrationCreateInputBuilder builder =
                GitLabPrometheusIntegrationCreateInputBuilder.builder(
                                ModelCatalogFixtures.prometheusIntegrationCreateInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenActiveIsNull() {
        final GitLabPrometheusIntegrationCreateInputBuilder builder =
                GitLabPrometheusIntegrationCreateInputBuilder.builder(
                                ModelCatalogFixtures.prometheusIntegrationCreateInput())
                        .active(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("active");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPrometheusIntegrationCreateInput input = GitLabPrometheusIntegrationCreateInputBuilder.builder()
                .projectPath("x")
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("active", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPrometheusIntegrationCreateInput input = GitLabPrometheusIntegrationCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .type(GitLabAlertManagementIntegrationType.PROMETHEUS)
                .active(true)
                .payloadExample("x")
                .payloadAttributeMappings(List.of(GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                        .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                        .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                        .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                        .build()))
                .name("x")
                .apiUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("type", "PROMETHEUS"),
                        entry("active", true),
                        entry("payloadExample", "x"),
                        entry(
                                "payloadAttributeMappings",
                                List.of(Map.ofEntries(
                                        entry("fieldName", "TITLE"),
                                        entry("path", List.of(GitLabPayloadAlertFieldPathSegment.of("text"))),
                                        entry("type", "ARRAY")))),
                        entry("name", "x"),
                        entry("apiUrl", "x"));
    }
}
