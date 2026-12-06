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
class GitLabAiAgenticChatInputTest {

    @Test
    void constructor_shouldRefuseNull_whenResourceIdIsNull() {
        final GitLabAiAgenticChatInputBuilder builder = GitLabAiAgenticChatInputBuilder.builder(
                        ModelCatalogFixtures.aiAgenticChatInput())
                .resourceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceId");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabAiAgenticChatInputBuilder builder = GitLabAiAgenticChatInputBuilder.builder(
                        ModelCatalogFixtures.aiAgenticChatInput())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiAgenticChatInput input = GitLabAiAgenticChatInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("resourceId", "x"), entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiAgenticChatInput input = GitLabAiAgenticChatInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .namespaceId("x")
                .currentFile(GitLabAiCurrentFileInputBuilder.builder()
                        .fileName("x")
                        .selectedText("x")
                        .build())
                .additionalContext(List.of(GitLabAiAdditionalContextInputBuilder.builder()
                        .id("x")
                        .category(GitLabAiAdditionalContextCategory.FILE)
                        .content("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("resourceId", "x"),
                        entry("content", "x"),
                        entry("namespaceId", "x"),
                        entry("currentFile", Map.ofEntries(entry("fileName", "x"), entry("selectedText", "x"))),
                        entry(
                                "additionalContext",
                                List.of(Map.ofEntries(
                                        entry("id", "x"), entry("category", "FILE"), entry("content", "x")))));
    }
}
