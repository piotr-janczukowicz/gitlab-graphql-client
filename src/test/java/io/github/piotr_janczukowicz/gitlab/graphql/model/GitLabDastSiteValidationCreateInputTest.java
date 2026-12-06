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
class GitLabDastSiteValidationCreateInputTest {

    private static GitLabDastSiteValidationCreateInputBuilder valid() {
        return GitLabDastSiteValidationCreateInputBuilder.builder(ModelCatalogFixtures.dastSiteValidationCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fullPath", valid().fullPath(null)),
                Arguments.of("dastSiteTokenId", valid().dastSiteTokenId(null)),
                Arguments.of("validationPath", valid().validationPath(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabDastSiteValidationCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastSiteValidationCreateInput input = GitLabDastSiteValidationCreateInputBuilder.builder()
                .fullPath("x")
                .dastSiteTokenId("x")
                .validationPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("fullPath", "x"), entry("dastSiteTokenId", "x"), entry("validationPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastSiteValidationCreateInput input = GitLabDastSiteValidationCreateInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .dastSiteTokenId("x")
                .validationPath("x")
                .strategy(GitLabDastSiteValidationStrategyEnum.TEXT_FILE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("dastSiteTokenId", "x"),
                        entry("validationPath", "x"),
                        entry("strategy", "TEXT_FILE"));
    }
}
