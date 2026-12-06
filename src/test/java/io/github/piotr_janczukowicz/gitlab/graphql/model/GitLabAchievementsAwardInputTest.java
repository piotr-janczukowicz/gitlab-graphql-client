package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAchievementsAwardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAchievementIdIsNull() {
        final GitLabAchievementsAwardInputBuilder builder = GitLabAchievementsAwardInputBuilder.builder(
                        ModelCatalogFixtures.achievementsAwardInput())
                .achievementId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("achievementId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitLabAchievementsAwardInputBuilder builder = GitLabAchievementsAwardInputBuilder.builder(
                        ModelCatalogFixtures.achievementsAwardInput())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAchievementsAwardInput input = GitLabAchievementsAwardInputBuilder.builder()
                .achievementId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("achievementId", "x"), entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAchievementsAwardInput input = GitLabAchievementsAwardInputBuilder.builder()
                .clientMutationId("x")
                .achievementId("x")
                .userId("x")
                .awardMessage("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("achievementId", "x"),
                        entry("userId", "x"),
                        entry("awardMessage", "x"));
    }
}
