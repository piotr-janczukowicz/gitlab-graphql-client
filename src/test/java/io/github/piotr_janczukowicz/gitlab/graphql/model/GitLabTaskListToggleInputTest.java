package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabTaskListToggleInputTest {

    private static GitLabTaskListToggleInputBuilder valid() {
        return GitLabTaskListToggleInputBuilder.builder(ModelCatalogFixtures.taskListToggleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("checked", valid().checked(null)),
                Arguments.of("lineSource", valid().lineSource(null)),
                Arguments.of("lineSourcepos", valid().lineSourcepos(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabTaskListToggleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTaskListToggleInput input = GitLabTaskListToggleInputBuilder.builder()
                .checked(true)
                .lineSource("x")
                .lineSourcepos("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("checked", true), entry("lineSource", "x"), entry("lineSourcepos", "x"));
    }
}
