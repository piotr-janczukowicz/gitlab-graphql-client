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
class GitLabUserAchievementPrioritiesUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUserAchievementIdsIsNull() {
        final GitLabUserAchievementPrioritiesUpdateInputBuilder builder =
                GitLabUserAchievementPrioritiesUpdateInputBuilder.builder(
                                ModelCatalogFixtures.userAchievementPrioritiesUpdateInput())
                        .userAchievementIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userAchievementIds");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserAchievementPrioritiesUpdateInput input =
                GitLabUserAchievementPrioritiesUpdateInputBuilder.builder()
                        .userAchievementIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userAchievementIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserAchievementPrioritiesUpdateInput input =
                GitLabUserAchievementPrioritiesUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .userAchievementIds(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("userAchievementIds", List.of("x")));
    }
}
