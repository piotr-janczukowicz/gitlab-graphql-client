package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAchievementsDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAchievementIdIsNull() {
        final GitLabAchievementsDeleteInputBuilder builder = GitLabAchievementsDeleteInputBuilder.builder(
                        ModelCatalogFixtures.achievementsDeleteInput())
                .achievementId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("achievementId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAchievementsDeleteInput input = GitLabAchievementsDeleteInputBuilder.builder()
                .achievementId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("achievementId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAchievementsDeleteInput input = GitLabAchievementsDeleteInputBuilder.builder()
                .clientMutationId("x")
                .achievementId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("achievementId", "x"));
    }
}
