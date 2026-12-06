package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabReleaseUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabReleaseUpdateInputBuilder builder = GitLabReleaseUpdateInputBuilder.builder(
                        ModelCatalogFixtures.releaseUpdateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTagNameIsNull() {
        final GitLabReleaseUpdateInputBuilder builder = GitLabReleaseUpdateInputBuilder.builder(
                        ModelCatalogFixtures.releaseUpdateInput())
                .tagName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tagName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabReleaseUpdateInput input = GitLabReleaseUpdateInputBuilder.builder()
                .projectPath("x")
                .tagName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("tagName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabReleaseUpdateInput input = GitLabReleaseUpdateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .tagName("x")
                .name("x")
                .description("x")
                .releasedAt(Instant.parse("2024-05-01T10:15:30Z"))
                .milestones(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("tagName", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("releasedAt", "2024-05-01T10:15:30Z"),
                        entry("milestones", List.of("x")));
    }
}
