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
class GitLabValueStreamUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabValueStreamUpdateInputBuilder builder = GitLabValueStreamUpdateInputBuilder.builder(
                        ModelCatalogFixtures.valueStreamUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabValueStreamUpdateInput input =
                GitLabValueStreamUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabValueStreamUpdateInput input = GitLabValueStreamUpdateInputBuilder.builder()
                .clientMutationId("x")
                .setting(GitLabValueStreamSettingInputBuilder.builder().build())
                .id("x")
                .name("x")
                .stages(List.of(
                        GitLabUpdateValueStreamStageInputBuilder.builder().build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("setting", Map.ofEntries()),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("stages", List.of(Map.ofEntries())));
    }
}
