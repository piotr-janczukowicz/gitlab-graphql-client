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
class GitLabReleaseCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabReleaseCreateInputBuilder builder = GitLabReleaseCreateInputBuilder.builder(
                        ModelCatalogFixtures.releaseCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTagNameIsNull() {
        final GitLabReleaseCreateInputBuilder builder = GitLabReleaseCreateInputBuilder.builder(
                        ModelCatalogFixtures.releaseCreateInput())
                .tagName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tagName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabReleaseCreateInput input = GitLabReleaseCreateInputBuilder.builder()
                .projectPath("x")
                .tagName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("tagName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabReleaseCreateInput input = GitLabReleaseCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .tagName("x")
                .tagMessage("x")
                .ref("x")
                .name("x")
                .description("x")
                .releasedAt(Instant.parse("2024-05-01T10:15:30Z"))
                .milestones(List.of("x"))
                .assets(GitLabReleaseAssetsInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("tagName", "x"),
                        entry("tagMessage", "x"),
                        entry("ref", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("releasedAt", "2024-05-01T10:15:30Z"),
                        entry("milestones", List.of("x")),
                        entry("assets", Map.ofEntries()));
    }
}
