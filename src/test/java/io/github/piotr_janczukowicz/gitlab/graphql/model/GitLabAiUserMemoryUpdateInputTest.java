package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiUserMemoryUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiUserMemoryUpdateInput input =
                GitLabAiUserMemoryUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiUserMemoryUpdateInput input = GitLabAiUserMemoryUpdateInputBuilder.builder()
                .clientMutationId("x")
                .namespaceId("x")
                .organizationId("x")
                .content(OptionalNull.of("x"))
                .version(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespaceId", "x"),
                        entry("organizationId", "x"),
                        entry("content", "x"),
                        entry("version", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenContentIsExplicitlyNull() {
        final GitLabAiUserMemoryUpdateInput input = GitLabAiUserMemoryUpdateInputBuilder.builder()
                .content(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("content", null);
    }

    @Test
    void toVariable_shouldSendNull_whenVersionIsExplicitlyNull() {
        final GitLabAiUserMemoryUpdateInput input = GitLabAiUserMemoryUpdateInputBuilder.builder()
                .version(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("version", null);
    }
}
