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
class GitLabVulnerabilitiesSeverityOverrideInputTest {

    private static GitLabVulnerabilitiesSeverityOverrideInputBuilder valid() {
        return GitLabVulnerabilitiesSeverityOverrideInputBuilder.builder(
                ModelCatalogFixtures.vulnerabilitiesSeverityOverrideInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("vulnerabilityIds", valid().vulnerabilityIds(null)),
                Arguments.of("severity", valid().severity(null)),
                Arguments.of("comment", valid().comment(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabVulnerabilitiesSeverityOverrideInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabVulnerabilitiesSeverityOverrideInput input =
                GitLabVulnerabilitiesSeverityOverrideInputBuilder.builder()
                        .vulnerabilityIds(List.of("x"))
                        .severity(GitLabVulnerabilitySeverity.INFO)
                        .comment("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("vulnerabilityIds", List.of("x")), entry("severity", "INFO"), entry("comment", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabVulnerabilitiesSeverityOverrideInput input =
                GitLabVulnerabilitiesSeverityOverrideInputBuilder.builder()
                        .clientMutationId("x")
                        .vulnerabilityIds(List.of("x"))
                        .severity(GitLabVulnerabilitySeverity.INFO)
                        .comment("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("vulnerabilityIds", List.of("x")),
                        entry("severity", "INFO"),
                        entry("comment", "x"));
    }
}
