package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallUserInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenUsernameIsNull() {
        final GitLabOncallUserInputTypeBuilder builder = GitLabOncallUserInputTypeBuilder.builder(
                        ModelCatalogFixtures.oncallUserInputType())
                .username(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("username");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOncallUserInputType input =
                GitLabOncallUserInputTypeBuilder.builder().username("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("username", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallUserInputType input = GitLabOncallUserInputTypeBuilder.builder()
                .username("x")
                .colorPalette(GitLabDataVisualizationColorEnum.BLUE)
                .colorWeight(GitLabDataVisualizationWeightEnum.WEIGHT_50)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("username", "x"), entry("colorPalette", "BLUE"), entry("colorWeight", "WEIGHT_50"));
    }
}
