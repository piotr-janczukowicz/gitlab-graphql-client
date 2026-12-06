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
class GitLabBulkUpdateSecurityAttributesInputTest {

    private static GitLabBulkUpdateSecurityAttributesInputBuilder valid() {
        return GitLabBulkUpdateSecurityAttributesInputBuilder.builder(
                ModelCatalogFixtures.bulkUpdateSecurityAttributesInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("items", valid().items(null)),
                Arguments.of("attributes", valid().attributes(null)),
                Arguments.of("mode", valid().mode(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabBulkUpdateSecurityAttributesInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBulkUpdateSecurityAttributesInput input = GitLabBulkUpdateSecurityAttributesInputBuilder.builder()
                .items(List.of("x"))
                .attributes(List.of("x"))
                .mode(GitLabSecurityAttributeBulkUpdateMode.ADD)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("items", List.of("x")), entry("attributes", List.of("x")), entry("mode", "ADD"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBulkUpdateSecurityAttributesInput input = GitLabBulkUpdateSecurityAttributesInputBuilder.builder()
                .clientMutationId("x")
                .items(List.of("x"))
                .attributes(List.of("x"))
                .mode(GitLabSecurityAttributeBulkUpdateMode.ADD)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("items", List.of("x")),
                        entry("attributes", List.of("x")),
                        entry("mode", "ADD"));
    }
}
