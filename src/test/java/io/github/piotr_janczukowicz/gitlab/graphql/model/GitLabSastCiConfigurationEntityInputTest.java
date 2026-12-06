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
class GitLabSastCiConfigurationEntityInputTest {

    private static GitLabSastCiConfigurationEntityInputBuilder valid() {
        return GitLabSastCiConfigurationEntityInputBuilder.builder(
                ModelCatalogFixtures.sastCiConfigurationEntityInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("field", valid().field(null)),
                Arguments.of("defaultValue", valid().defaultValue(null)),
                Arguments.of("value", valid().value(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabSastCiConfigurationEntityInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSastCiConfigurationEntityInput input = GitLabSastCiConfigurationEntityInputBuilder.builder()
                .field("x")
                .defaultValue("x")
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("field", "x"), entry("defaultValue", "x"), entry("value", "x"));
    }
}
