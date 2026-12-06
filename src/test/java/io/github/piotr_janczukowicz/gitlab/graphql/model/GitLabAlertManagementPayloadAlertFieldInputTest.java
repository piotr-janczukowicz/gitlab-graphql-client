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
class GitLabAlertManagementPayloadAlertFieldInputTest {

    private static GitLabAlertManagementPayloadAlertFieldInputBuilder valid() {
        return GitLabAlertManagementPayloadAlertFieldInputBuilder.builder(
                ModelCatalogFixtures.alertManagementPayloadAlertFieldInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fieldName", valid().fieldName(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAlertManagementPayloadAlertFieldInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAlertManagementPayloadAlertFieldInput input =
                GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                        .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                        .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                        .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fieldName", "TITLE"),
                        entry("path", List.of(GitLabPayloadAlertFieldPathSegment.of("text"))),
                        entry("type", "ARRAY"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAlertManagementPayloadAlertFieldInput input =
                GitLabAlertManagementPayloadAlertFieldInputBuilder.builder()
                        .fieldName(GitLabAlertManagementPayloadAlertFieldName.TITLE)
                        .path(List.of(GitLabPayloadAlertFieldPathSegment.of("text")))
                        .label("x")
                        .type(GitLabAlertManagementPayloadAlertFieldType.ARRAY)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fieldName", "TITLE"),
                        entry("path", List.of(GitLabPayloadAlertFieldPathSegment.of("text"))),
                        entry("label", "x"),
                        entry("type", "ARRAY"));
    }
}
