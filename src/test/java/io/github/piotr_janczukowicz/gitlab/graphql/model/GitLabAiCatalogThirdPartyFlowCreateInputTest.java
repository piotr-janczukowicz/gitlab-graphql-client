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
class GitLabAiCatalogThirdPartyFlowCreateInputTest {

    private static GitLabAiCatalogThirdPartyFlowCreateInputBuilder valid() {
        return GitLabAiCatalogThirdPartyFlowCreateInputBuilder.builder(
                ModelCatalogFixtures.aiCatalogThirdPartyFlowCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("description", valid().description(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("definition", valid().definition(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiCatalogThirdPartyFlowCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogThirdPartyFlowCreateInput input = GitLabAiCatalogThirdPartyFlowCreateInputBuilder.builder()
                .description("x")
                .name("x")
                .projectId("x")
                .definition("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("projectId", "x"),
                        entry("definition", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogThirdPartyFlowCreateInput input = GitLabAiCatalogThirdPartyFlowCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .name("x")
                .projectId("x")
                .isPublic(true)
                .visibility(GitLabAiCatalogItemVisibility.PRIVATE)
                .release(true)
                .definition("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("projectId", "x"),
                        entry("public", true),
                        entry("visibility", "PRIVATE"),
                        entry("release", true),
                        entry("definition", "x"));
    }
}
