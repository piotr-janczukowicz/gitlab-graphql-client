package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUpdateAlertStatusInputTest {

    private static GitLabUpdateAlertStatusInputBuilder valid() {
        return GitLabUpdateAlertStatusInputBuilder.builder(ModelCatalogFixtures.updateAlertStatusInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("status", valid().status(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabUpdateAlertStatusInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateAlertStatusInput input = GitLabUpdateAlertStatusInputBuilder.builder()
                .projectPath("x")
                .iid("x")
                .status(GitLabAlertManagementStatus.TRIGGERED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("projectPath", "x"), entry("iid", "x"), entry("status", "TRIGGERED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateAlertStatusInput input = GitLabUpdateAlertStatusInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .iid("x")
                .status(GitLabAlertManagementStatus.TRIGGERED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("status", "TRIGGERED"));
    }
}
