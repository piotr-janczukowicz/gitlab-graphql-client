package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemDecisionOptionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabWorkItemDecisionOptionInputBuilder builder = GitLabWorkItemDecisionOptionInputBuilder.builder(
                        ModelCatalogFixtures.workItemDecisionOptionInput())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemDecisionOptionInput input =
                GitLabWorkItemDecisionOptionInputBuilder.builder().content("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemDecisionOptionInput input = GitLabWorkItemDecisionOptionInputBuilder.builder()
                .content("x")
                .description("x")
                .recommended(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("content", "x"), entry("description", "x"), entry("recommended", true));
    }
}
