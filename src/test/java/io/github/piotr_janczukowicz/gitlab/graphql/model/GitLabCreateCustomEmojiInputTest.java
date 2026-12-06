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
class GitLabCreateCustomEmojiInputTest {

    private static GitLabCreateCustomEmojiInputBuilder valid() {
        return GitLabCreateCustomEmojiInputBuilder.builder(ModelCatalogFixtures.createCustomEmojiInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreateCustomEmojiInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateCustomEmojiInput input = GitLabCreateCustomEmojiInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .url("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("name", "x"), entry("url", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateCustomEmojiInput input = GitLabCreateCustomEmojiInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .name("x")
                .url("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("groupPath", "x"), entry("name", "x"), entry("url", "x"));
    }
}
