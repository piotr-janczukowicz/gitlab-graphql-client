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
class GitLabSecurityAttributeCreateInputTest {

    private static GitLabSecurityAttributeCreateInputBuilder valid() {
        return GitLabSecurityAttributeCreateInputBuilder.builder(ModelCatalogFixtures.securityAttributeCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("attributes", valid().attributes(null)),
                Arguments.of("categoryId", valid().categoryId(null)),
                Arguments.of("namespaceId", valid().namespaceId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabSecurityAttributeCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityAttributeCreateInput input = GitLabSecurityAttributeCreateInputBuilder.builder()
                .attributes(List.of(GitLabSecurityAttributeInputBuilder.builder()
                        .name("x")
                        .description("x")
                        .color("x")
                        .build()))
                .categoryId("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "attributes",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("description", "x"), entry("color", "x")))),
                        entry("categoryId", "x"),
                        entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityAttributeCreateInput input = GitLabSecurityAttributeCreateInputBuilder.builder()
                .clientMutationId("x")
                .attributes(List.of(GitLabSecurityAttributeInputBuilder.builder()
                        .name("x")
                        .description("x")
                        .color("x")
                        .build()))
                .categoryId("x")
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry(
                                "attributes",
                                List.of(Map.ofEntries(
                                        entry("name", "x"), entry("description", "x"), entry("color", "x")))),
                        entry("categoryId", "x"),
                        entry("namespaceId", "x"));
    }
}
