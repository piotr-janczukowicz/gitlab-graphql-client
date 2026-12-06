package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIterationCadenceUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabIterationCadenceUpdateInputBuilder builder = GitLabIterationCadenceUpdateInputBuilder.builder(
                        ModelCatalogFixtures.iterationCadenceUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIterationCadenceUpdateInput input =
                GitLabIterationCadenceUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIterationCadenceUpdateInput input = GitLabIterationCadenceUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .title("x")
                .durationInWeeks(1)
                .iterationsInAdvance(1)
                .startDate(Instant.parse("2024-05-01T10:15:30Z"))
                .automatic(true)
                .active(true)
                .rollOver(true)
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("title", "x"),
                        entry("durationInWeeks", 1),
                        entry("iterationsInAdvance", 1),
                        entry("startDate", "2024-05-01T10:15:30Z"),
                        entry("automatic", true),
                        entry("active", true),
                        entry("rollOver", true),
                        entry("description", "x"));
    }
}
