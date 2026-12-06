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
class GitLabCdVersionSetCreateInputTest {

    private static GitLabCdVersionSetCreateInputBuilder valid() {
        return GitLabCdVersionSetCreateInputBuilder.builder(ModelCatalogFixtures.cdVersionSetCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("applicationId", valid().applicationId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("versionIds", valid().versionIds(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCdVersionSetCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdVersionSetCreateInput input = GitLabCdVersionSetCreateInputBuilder.builder()
                .applicationId("x")
                .name("x")
                .versionIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("applicationId", "x"), entry("name", "x"), entry("versionIds", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdVersionSetCreateInput input = GitLabCdVersionSetCreateInputBuilder.builder()
                .clientMutationId("x")
                .applicationId("x")
                .name("x")
                .description("x")
                .versionIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("applicationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("versionIds", List.of("x")));
    }
}
