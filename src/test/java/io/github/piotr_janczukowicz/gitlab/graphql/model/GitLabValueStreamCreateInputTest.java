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
class GitLabValueStreamCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabValueStreamCreateInputBuilder builder = GitLabValueStreamCreateInputBuilder.builder(
                        ModelCatalogFixtures.valueStreamCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabValueStreamCreateInputBuilder builder = GitLabValueStreamCreateInputBuilder.builder(
                        ModelCatalogFixtures.valueStreamCreateInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabValueStreamCreateInput input = GitLabValueStreamCreateInputBuilder.builder()
                .name("x")
                .namespacePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabValueStreamCreateInput input = GitLabValueStreamCreateInputBuilder.builder()
                .clientMutationId("x")
                .setting(GitLabValueStreamSettingInputBuilder.builder().build())
                .name("x")
                .stages(List.of(GitLabCreateValueStreamStageInputBuilder.builder()
                        .name("x")
                        .build()))
                .namespacePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("setting", Map.ofEntries()),
                        entry("name", "x"),
                        entry("stages", List.of(Map.ofEntries(entry("name", "x")))),
                        entry("namespacePath", "x"));
    }
}
