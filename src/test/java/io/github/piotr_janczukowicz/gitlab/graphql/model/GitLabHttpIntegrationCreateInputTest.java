package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabHttpIntegrationCreateInputTest {

    private static GitLabHttpIntegrationCreateInputBuilder valid() {
        return GitLabHttpIntegrationCreateInputBuilder.builder(ModelCatalogFixtures.httpIntegrationCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("active", valid().active(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabHttpIntegrationCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabHttpIntegrationCreateInput input = GitLabHttpIntegrationCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("name", "x"), entry("active", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabHttpIntegrationCreateInput input = GitLabHttpIntegrationCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .name("x")
                .type(GitLabAlertManagementIntegrationType.PROMETHEUS)
                .active(true)
                .payloadExample("x")
                .payloadAttributeMappings(List.of(GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                        .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                        .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                        .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("type", "PROMETHEUS"),
                        entry("active", true),
                        entry("payloadExample", "x"),
                        entry(
                                "payloadAttributeMappings",
                                List.of(Map.ofEntries(
                                        entry("fieldName", "TITLE"),
                                        entry("path", List.of(GitLabPayloadAlertFieldPathSegment.of("text"))),
                                        entry("type", "ARRAY")))));
    }
}
