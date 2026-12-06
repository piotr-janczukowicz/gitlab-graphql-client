package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAchievementsRevokeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUserAchievementIdIsNull() {
        final GitLabAchievementsRevokeInputBuilder builder = GitLabAchievementsRevokeInputBuilder.builder(
                        ModelCatalogFixtures.achievementsRevokeInput())
                .userAchievementId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userAchievementId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAchievementsRevokeInput input = GitLabAchievementsRevokeInputBuilder.builder()
                .userAchievementId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userAchievementId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAchievementsRevokeInput input = GitLabAchievementsRevokeInputBuilder.builder()
                .clientMutationId("x")
                .userAchievementId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("userAchievementId", "x"));
    }
}
