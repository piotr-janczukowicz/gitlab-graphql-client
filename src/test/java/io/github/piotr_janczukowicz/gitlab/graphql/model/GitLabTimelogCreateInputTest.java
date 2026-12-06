package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabTimelogCreateInputTest {

    private static GitLabTimelogCreateInputBuilder valid() {
        return GitLabTimelogCreateInputBuilder.builder(ModelCatalogFixtures.timelogCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("timeSpent", valid().timeSpent(null)),
                Arguments.of("summary", valid().summary(null)),
                Arguments.of("issuableId", valid().issuableId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabTimelogCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTimelogCreateInput input = GitLabTimelogCreateInputBuilder.builder()
                .timeSpent("x")
                .summary("x")
                .issuableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("timeSpent", "x"), entry("summary", "x"), entry("issuableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimelogCreateInput input = GitLabTimelogCreateInputBuilder.builder()
                .clientMutationId("x")
                .timeSpent("x")
                .spentAt(Instant.parse("2024-05-01T10:15:30Z"))
                .summary("x")
                .issuableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("timeSpent", "x"),
                        entry("spentAt", "2024-05-01T10:15:30Z"),
                        entry("summary", "x"),
                        entry("issuableId", "x"));
    }
}
