package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAchievementsCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabAchievementsCreateInputBuilder builder = GitLabAchievementsCreateInputBuilder.builder(
                        ModelCatalogFixtures.achievementsCreateInput())
                .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabAchievementsCreateInputBuilder builder = GitLabAchievementsCreateInputBuilder.builder(
                        ModelCatalogFixtures.achievementsCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAchievementsCreateInput input = GitLabAchievementsCreateInputBuilder.builder()
                .namespaceId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespaceId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAchievementsCreateInput input = GitLabAchievementsCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespaceId("x")
                .name("x")
                .avatar(Upload.of("a.txt", "text/plain", new byte[] {1}))
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespaceId", "x"),
                        entry("name", "x"),
                        entry("avatar", Upload.of("a.txt", "text/plain", new byte[] {1})),
                        entry("description", "x"));
    }
}
