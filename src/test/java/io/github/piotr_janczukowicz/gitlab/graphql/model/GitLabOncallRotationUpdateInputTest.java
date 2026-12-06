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
class GitLabOncallRotationUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabOncallRotationUpdateInputBuilder builder = GitLabOncallRotationUpdateInputBuilder.builder(
                        ModelCatalogFixtures.oncallRotationUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOncallRotationUpdateInput input =
                GitLabOncallRotationUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallRotationUpdateInput input = GitLabOncallRotationUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .startsAt(GitLabOncallRotationDateInputTypeBuilder.builder()
                        .date("x")
                        .time("x")
                        .build())
                .endsAt(GitLabOncallRotationDateInputTypeBuilder.builder()
                        .date("x")
                        .time("x")
                        .build())
                .rotationLength(GitLabOncallRotationLengthInputTypeBuilder.builder()
                        .length(1)
                        .unit(GitLabOncallRotationUnitEnum.HOURS)
                        .build())
                .activePeriod(GitLabOncallRotationActivePeriodInputTypeBuilder.builder()
                        .startTime("x")
                        .endTime("x")
                        .build())
                .participants(List.of(
                        GitLabOncallUserInputTypeBuilder.builder().username("x").build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("startsAt", Map.ofEntries(entry("date", "x"), entry("time", "x"))),
                        entry("endsAt", Map.ofEntries(entry("date", "x"), entry("time", "x"))),
                        entry("rotationLength", Map.ofEntries(entry("length", 1), entry("unit", "HOURS"))),
                        entry("activePeriod", Map.ofEntries(entry("startTime", "x"), entry("endTime", "x"))),
                        entry("participants", List.of(Map.ofEntries(entry("username", "x")))));
    }
}
