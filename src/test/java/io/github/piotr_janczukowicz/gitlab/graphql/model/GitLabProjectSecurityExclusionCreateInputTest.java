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
class GitLabProjectSecurityExclusionCreateInputTest {

    private static GitLabProjectSecurityExclusionCreateInputBuilder valid() {
        return GitLabProjectSecurityExclusionCreateInputBuilder.builder(
                ModelCatalogFixtures.projectSecurityExclusionCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("scanner", valid().scanner(null)),
                Arguments.of("value", valid().value(null)),
                Arguments.of("active", valid().active(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectSecurityExclusionCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSecurityExclusionCreateInput input =
                GitLabProjectSecurityExclusionCreateInputBuilder.builder()
                        .projectPath("x")
                        .type(GitLabExclusionTypeEnum.PATH)
                        .scanner(GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION)
                        .value("x")
                        .active(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("type", "PATH"),
                        entry("scanner", "SECRET_PUSH_PROTECTION"),
                        entry("value", "x"),
                        entry("active", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecurityExclusionCreateInput input =
                GitLabProjectSecurityExclusionCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .type(GitLabExclusionTypeEnum.PATH)
                        .scanner(GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION)
                        .value("x")
                        .active(true)
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("type", "PATH"),
                        entry("scanner", "SECRET_PUSH_PROTECTION"),
                        entry("value", "x"),
                        entry("active", true),
                        entry("description", "x"));
    }
}
