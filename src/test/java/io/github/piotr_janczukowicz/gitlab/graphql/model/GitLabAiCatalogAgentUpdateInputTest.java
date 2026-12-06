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
class GitLabAiCatalogAgentUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogAgentUpdateInputBuilder builder = GitLabAiCatalogAgentUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiCatalogAgentUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogAgentUpdateInput input =
                GitLabAiCatalogAgentUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogAgentUpdateInput input = GitLabAiCatalogAgentUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .description("x")
                .name("x")
                .isPublic(true)
                .visibility(GitLabAiCatalogItemVisibility.PRIVATE)
                .release(true)
                .systemPrompt("x")
                .tools(List.of("x"))
                .mcpTools(List.of("x"))
                .userPrompt("x")
                .versionBump(GitLabAiCatalogVersionBump.MAJOR)
                .mcpServers(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("public", true),
                        entry("visibility", "PRIVATE"),
                        entry("release", true),
                        entry("systemPrompt", "x"),
                        entry("tools", List.of("x")),
                        entry("mcpTools", List.of("x")),
                        entry("userPrompt", "x"),
                        entry("versionBump", "MAJOR"),
                        entry("mcpServers", List.of("x")));
    }
}
