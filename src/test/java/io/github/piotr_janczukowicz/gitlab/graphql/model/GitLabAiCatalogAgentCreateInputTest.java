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
class GitLabAiCatalogAgentCreateInputTest {

    private static GitLabAiCatalogAgentCreateInputBuilder valid() {
        return GitLabAiCatalogAgentCreateInputBuilder.builder(ModelCatalogFixtures.aiCatalogAgentCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("description", valid().description(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("systemPrompt", valid().systemPrompt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiCatalogAgentCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogAgentCreateInput input = GitLabAiCatalogAgentCreateInputBuilder.builder()
                .description("x")
                .name("x")
                .projectId("x")
                .systemPrompt("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("projectId", "x"),
                        entry("systemPrompt", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogAgentCreateInput input = GitLabAiCatalogAgentCreateInputBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .name("x")
                .projectId("x")
                .isPublic(true)
                .visibility(GitLabAiCatalogItemVisibility.PRIVATE)
                .release(true)
                .systemPrompt("x")
                .tools(List.of("x"))
                .mcpTools(List.of("x"))
                .userPrompt("x")
                .mcpServers(List.of("x"))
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
                        entry("systemPrompt", "x"),
                        entry("tools", List.of("x")),
                        entry("mcpTools", List.of("x")),
                        entry("userPrompt", "x"),
                        entry("mcpServers", List.of("x")));
    }
}
