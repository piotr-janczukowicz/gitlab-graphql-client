package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabOncallRotationCreateInputTest {

    private static GitLabOncallRotationCreateInputBuilder valid() {
        return GitLabOncallRotationCreateInputBuilder.builder(ModelCatalogFixtures.oncallRotationCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("scheduleIid", valid().scheduleIid(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("startsAt", valid().startsAt(null)),
                Arguments.of("rotationLength", valid().rotationLength(null)),
                Arguments.of("participants", valid().participants(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabOncallRotationCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOncallRotationCreateInput input = GitLabOncallRotationCreateInputBuilder.builder()
                .projectPath("x")
                .scheduleIid("x")
                .name("x")
                .startsAt(GitLabOncallRotationDateInputTypeBuilder.builder()
                        .date("x")
                        .time("x")
                        .build())
                .rotationLength(GitLabOncallRotationLengthInputTypeBuilder.builder()
                        .length(1)
                        .unit(GitLabOncallRotationUnitEnum.HOURS)
                        .build())
                .participants(List.of(
                        GitLabOncallUserInputTypeBuilder.builder().username("x").build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("scheduleIid", "x"),
                        entry("name", "x"),
                        entry("startsAt", Map.ofEntries(entry("date", "x"), entry("time", "x"))),
                        entry("rotationLength", Map.ofEntries(entry("length", 1), entry("unit", "HOURS"))),
                        entry("participants", List.of(Map.ofEntries(entry("username", "x")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOncallRotationCreateInput input = GitLabOncallRotationCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .scheduleIid("x")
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
                        entry("projectPath", "x"),
                        entry("scheduleIid", "x"),
                        entry("name", "x"),
                        entry("startsAt", Map.ofEntries(entry("date", "x"), entry("time", "x"))),
                        entry("endsAt", Map.ofEntries(entry("date", "x"), entry("time", "x"))),
                        entry("rotationLength", Map.ofEntries(entry("length", 1), entry("unit", "HOURS"))),
                        entry("activePeriod", Map.ofEntries(entry("startTime", "x"), entry("endTime", "x"))),
                        entry("participants", List.of(Map.ofEntries(entry("username", "x")))));
    }
}
