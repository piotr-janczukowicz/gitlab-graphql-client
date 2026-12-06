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
class GitLabWorkItemConvertTaskInputTest {

    private static GitLabWorkItemConvertTaskInputBuilder valid() {
        return GitLabWorkItemConvertTaskInputBuilder.builder(ModelCatalogFixtures.workItemConvertTaskInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("lineNumberEnd", valid().lineNumberEnd(null)),
                Arguments.of("lineNumberStart", valid().lineNumberStart(null)),
                Arguments.of("lockVersion", valid().lockVersion(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("workItemTypeId", valid().workItemTypeId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabWorkItemConvertTaskInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemConvertTaskInput input = GitLabWorkItemConvertTaskInputBuilder.builder()
                .lineNumberEnd(1)
                .lineNumberStart(1)
                .lockVersion(1)
                .title("x")
                .workItemTypeId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("lineNumberEnd", 1),
                        entry("lineNumberStart", 1),
                        entry("lockVersion", 1),
                        entry("title", "x"),
                        entry("workItemTypeId", "x"));
    }
}
