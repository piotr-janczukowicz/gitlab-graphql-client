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
class GitLabJobPlayInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabJobPlayInputBuilder builder = GitLabJobPlayInputBuilder.builder(ModelCatalogFixtures.jobPlayInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabJobPlayInput input =
                GitLabJobPlayInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabJobPlayInput input = GitLabJobPlayInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .variables(List.of(GitLabCiVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .build()))
                .inputs(List.of(GitLabCiInputsInputBuilder.builder()
                        .name("x")
                        .value(GitLabCiInputsValue.of("text"))
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))),
                        entry(
                                "inputs",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("value", GitLabCiInputsValue.of("text"))))));
    }
}
